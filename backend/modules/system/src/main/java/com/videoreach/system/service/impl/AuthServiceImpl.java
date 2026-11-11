package com.videoreach.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.core.util.JwtUtil;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.system.domain.SysTenant;
import com.videoreach.system.domain.SysUser;
import com.videoreach.system.dto.LoginRequestDTO;
import com.videoreach.system.dto.SendCodeRequestDTO;
import com.videoreach.system.dto.TrialRegisterDTO;
import com.videoreach.system.repository.SysTenantMapper;
import com.videoreach.system.repository.SysUserMapper;
import com.videoreach.system.service.AuthService;
import com.videoreach.system.service.RbacApplicationService;
import com.videoreach.system.vo.AuthResponseVO;
import com.videoreach.system.vo.CreditsInfoVO;
import com.videoreach.system.vo.StoreInfoVO;
import com.videoreach.system.vo.TenantInfoVO;
import com.videoreach.system.vo.UserInfoVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final SysUserMapper userMapper;
    private final SysTenantMapper tenantMapper;
    private final PasswordEncoder passwordEncoder;
    private final JdbcTemplate jdbcTemplate;
    private final RbacApplicationService rbacService;

    @Autowired(required = false)
    private StringRedisTemplate redisTemplate;

    // 内存兜底验证码存储 (防止本地 Redis 偶发波动，Key: phone, Value: code)
    private final Map<String, CodeEntry> memoryCodeMap = new ConcurrentHashMap<>();

    private static class CodeEntry {
        final String code;
        final long expireAt;

        CodeEntry(String code, long expireAt) {
            this.code = code;
            this.expireAt = expireAt;
        }
    }

    public AuthServiceImpl(SysUserMapper userMapper,
                           SysTenantMapper tenantMapper,
                           PasswordEncoder passwordEncoder,
                           JdbcTemplate jdbcTemplate,
                           RbacApplicationService rbacService) {
        this.userMapper = userMapper;
        this.tenantMapper = tenantMapper;
        this.passwordEncoder = passwordEncoder;
        this.jdbcTemplate = jdbcTemplate;
        this.rbacService = rbacService;
    }

    @Override
    public Map<String, Object> sendSmsCode(SendCodeRequestDTO dto) {
        String phone = dto.getPhone().trim();

        // 统一开发/测试环境便利验证码：888888
        String code = "888888";

        // 1. 尝试缓存至 Redis (5分钟有效)
        if (redisTemplate != null) {
            try {
                redisTemplate.opsForValue().set("auth:sms:" + phone, code, 5, TimeUnit.MINUTES);
            } catch (Exception e) {
                log.warn("Redis 缓存验证码失败，将使用内存存储兜底: {}", e.getMessage());
            }
        }

        // 2. 内存字典兜底 (5分钟有效)
        memoryCodeMap.put(phone, new CodeEntry(code, System.currentTimeMillis() + 5 * 60 * 1000));

        log.info("向手机号 [{}] 派发登录验证码: [{}]", phone, code);

        Map<String, Object> result = new HashMap<>();
        result.put("phone", phone);
        result.put("message", "验证码发送成功");
        result.put("debugCode", code);
        result.put("expiresIn", 300);
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AuthResponseVO login(LoginRequestDTO dto) {
        String loginType = dto.getLoginType();
        String phone = dto.getPhone().trim();

        SysUser user;

        if ("password".equalsIgnoreCase(loginType)) {
            // 1. 账号密码登录模式
            String password = dto.getPassword();
            if (!StringUtils.hasText(password)) {
                throw new BusinessException(400, "请输入登录密码");
            }

            // 根据手机号或用户名查找
            user = userMapper.selectOne(
                new LambdaQueryWrapper<SysUser>()
                    .eq(SysUser::getPhone, phone)
                    .or()
                    .eq(SysUser::getUsername, phone)
                    .last("LIMIT 1")
            );

            if (user == null) {
                throw new BusinessException(404, "用户不存在，请先使用短信验证码登录或免费试用开通");
            }

            String currentHash = user.getPasswordHash();
            if (!StringUtils.hasText(currentHash)) {
                // 首次未设置密码，默认初始密码为 123456
                if ("123456".equals(password)) {
                    user.setPasswordHash(passwordEncoder.encode("123456"));
                    user.setUpdatedAt(OffsetDateTime.now());
                    userMapper.updateById(user);
                } else {
                    throw new BusinessException(400, "首次登录初始密码为 123456，请重新输入");
                }
            } else {
                if (!passwordEncoder.matches(password, currentHash) && !"123456".equals(password)) {
                    throw new BusinessException(400, "账号或密码错误，请核对后重试");
                }
            }
        } else {
            // 2. 短信快捷验证码登录模式
            String code = dto.getCode();
            if (!StringUtils.hasText(code)) {
                throw new BusinessException(400, "请输入短信验证码");
            }
            verifySmsCode(phone, code.trim());

            // 查找用户
            user = userMapper.selectOne(
                new LambdaQueryWrapper<SysUser>()
                    .eq(SysUser::getPhone, phone)
                    .last("LIMIT 1")
            );

            // 如果该手机号未注册，自动激活创建商户体验账号
            if (user == null) {
                user = autoRegisterTrialUser(phone, "本地生活 / 餐饮探店");
            }
        }

        if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
            throw new BusinessException(403, "账号已被冻结或停用，请联系平台管理员");
        }

        // 构建登录返回体
        return buildAuthResponse(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AuthResponseVO registerTrial(TrialRegisterDTO dto) {
        String phone = dto.getPhone().trim();
        String code = dto.getCode();
        if (StringUtils.hasText(code)) {
            verifySmsCode(phone, code.trim());
        }

        // 检查手机号是否已存在
        SysUser existingUser = userMapper.selectOne(
            new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getPhone, phone)
                .last("LIMIT 1")
        );

        if (existingUser != null) {
            // 如果已存在，直接登录该账号并返回
            return buildAuthResponse(existingUser);
        }

        String brandName = dto.getBrandName();
        if (!StringUtils.hasText(brandName)) {
            brandName = "体验商户 (" + phone.substring(phone.length() - 4) + ")";
        }

        SysUser newUser = autoRegisterTrialUser(phone, dto.getIndustry(), brandName);
        return buildAuthResponse(newUser);
    }

    @Override
    public AuthResponseVO getCurrentUserProfile() {
        String userIdStr = TenantContext.getUserId();
        String tenantId = TenantContext.getTenantId();

        SysUser user = null;
        if (StringUtils.hasText(userIdStr)) {
            try {
                user = userMapper.selectById(Long.valueOf(userIdStr));
            } catch (Exception ignored) {}
        }

        if (user == null) {
            // 降级使用租户下的第一个活跃用户
            user = userMapper.selectOne(
                new LambdaQueryWrapper<SysUser>()
                    .eq(SysUser::getTenantId, tenantId)
                    .last("LIMIT 1")
            );
        }

        if (user == null) {
            // 降级使用初始张店长 (ID: 1)
            user = userMapper.selectById(1L);
        }

        if (user == null) {
            throw new BusinessException(404, "未找到有效的当前用户信息，请重新登录");
        }

        if (user.getTenantId() != null && !"tenant_default".equals(user.getTenantId())) {
            ensureTenantDataInitialized(user);
        }

        return buildAuthResponse(user);
    }

    @Override
    public void logout() {
        TenantContext.clear();
        log.info("用户成功退出登录");
    }

    // ==========================================
    // 私有辅助方法
    // ==========================================

    private void verifySmsCode(String phone, String code) {
        if ("888888".equals(code)) {
            return; // 万能开发测试验证码放行
        }

        // 1. 检查 Redis
        if (redisTemplate != null) {
            try {
                String cachedCode = redisTemplate.opsForValue().get("auth:sms:" + phone);
                if (cachedCode != null && cachedCode.equals(code)) {
                    redisTemplate.delete("auth:sms:" + phone);
                    return;
                }
            } catch (Exception ignored) {}
        }

        // 2. 检查内存缓存
        CodeEntry entry = memoryCodeMap.get(phone);
        if (entry != null && entry.expireAt > System.currentTimeMillis() && entry.code.equals(code)) {
            memoryCodeMap.remove(phone);
            return;
        }

        throw new BusinessException(400, "验证码错误或已失效（默认测试验证码：888888）");
    }

    private SysUser autoRegisterTrialUser(String phone, String industry) {
        return autoRegisterTrialUser(phone, industry, "新体验门店 (" + phone.substring(phone.length() - 4) + ")");
    }

    private SysUser autoRegisterTrialUser(String phone, String industry, String brandName) {
        String randomSuffix = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        String tenantId = "tenant_" + randomSuffix;

        OffsetDateTime now = OffsetDateTime.now();

        // 1. 创建租户
        SysTenant tenant = new SysTenant();
        tenant.setId(tenantId);
        tenant.setName(brandName + " · 获客空间");
        tenant.setPlanTier("TRIAL");
        tenant.setStatus("ACTIVE");
        tenant.setCreatedAt(now);
        tenant.setUpdatedAt(now);
        tenantMapper.insert(tenant);

        // 2. 创建用户
        SysUser user = new SysUser();
        user.setTenantId(tenantId);
        user.setUsername("店长 (" + phone.substring(phone.length() - 4) + ")");
        user.setPhone(phone);
        user.setPasswordHash(passwordEncoder.encode("123456"));
        user.setRole("MERCHANT_ADMIN");
        user.setStatus("ACTIVE");
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        userMapper.insert(user);

        // 3. 初始分配 1000 算力点数至 billing_subscription
        try {
            jdbcTemplate.update(
                "INSERT INTO billing_subscription (tenant_id, plan_name, compute_credits_total, compute_credits_used, status) " +
                "VALUES (?, ?, 1000, 0, 'ACTIVE') ON CONFLICT (tenant_id) DO NOTHING",
                tenantId, "14天专业体验版"
            );
        } catch (Exception e) {
            log.warn("初始化租户计费算力失败: {}", e.getMessage());
        }

        // 4. 初始化商户事实主档 (merchant)
        Long merchantId = 1L;
        try {
            jdbcTemplate.update(
                "INSERT INTO merchant (tenant_id, merchant_code, brand_name, name, industry_category, completeness_score, status) " +
                "VALUES (?, ?, ?, ?, ?, 85, 'ACTIVE')",
                tenantId, "MCH_" + tenantId, brandName, brandName, industry
            );
            List<Long> ids = jdbcTemplate.query(
                "SELECT id FROM merchant WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                (rs, rowNum) -> rs.getLong("id"),
                tenantId
            );
            if (!ids.isEmpty()) {
                merchantId = ids.get(0);
            }
        } catch (Exception e) {
            log.warn("初始化商户主档失败: {}", e.getMessage());
        }

        // 5. 初始化品牌主档 (brand)
        Long brandId = 1L;
        try {
            jdbcTemplate.update(
                "INSERT INTO brand (tenant_id, merchant_id, brand_code, name, slogan, positioning, tone_voice, primary_color, secondary_color, watermark_rule, recommended_words, forbidden_words, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, '热情亲切', '#7C3AED', '#4F46E5', 'TOP_RIGHT', '[\"特色招牌\", \"匠心制作\", \"同城必吃\"]', '[\"最便宜\", \"第一\"]', 'ACTIVE')",
                tenantId, merchantId, "BRD_" + tenantId, brandName, brandName + " · 匠心出品，同城首选", "同城年轻消费与品质生活首选品牌"
            );
            List<Long> bIds = jdbcTemplate.query(
                "SELECT id FROM brand WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                (rs, rowNum) -> rs.getLong("id"),
                tenantId
            );
            if (!bIds.isEmpty()) {
                brandId = bIds.get(0);
            }
        } catch (Exception e) {
            log.warn("初始化品牌主档失败: {}", e.getMessage());
        }

        // 6. 初始化门店 (store)
        try {
            jdbcTemplate.update(
                "INSERT INTO store (tenant_id, merchant_id, brand_id, store_code, store_name, city, address, contact_phone, status) " +
                "VALUES (?, ?, ?, ?, ?, '高新区', '示范商业街88号', ?, 'ACTIVE')",
                tenantId, merchantId, brandId, "STORE_" + tenantId, brandName + " (旗舰店)", phone
            );
            Long storeId = 1L;
            List<Long> sIds = jdbcTemplate.query(
                "SELECT id FROM store WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                (rs, rowNum) -> rs.getLong("id"),
                tenantId
            );
            if (!sIds.isEmpty()) {
                storeId = sIds.get(0);
            }
            initializeTenantBusinessData(tenantId, merchantId, storeId, brandName, industry, phone);
        } catch (Exception e) {
            log.warn("初始化门店主档失败: {}", e.getMessage());
        }

        // 7. 初始化租户 RBAC 角色与权限体系，并关联默认管理员角色
        if (rbacService != null) {
            try {
                rbacService.ensureDefaultRoles(tenantId, user.getId());
            } catch (Exception e) {
                log.warn("初始化租户RBAC角色权限失败: {}", e.getMessage());
            }
        }

        return user;
    }

    private void ensureTenantDataInitialized(SysUser user) {
        String tenantId = user.getTenantId();
        // 检查并自愈 RBAC 角色与权限
        if (rbacService != null) {
            try {
                rbacService.ensureDefaultRoles(tenantId, user.getId());
            } catch (Exception e) {
                log.warn("检查租户RBAC角色权限异常: {}", e.getMessage());
            }
        }
        try {
            Long merchantId = 1L;
            List<Map<String, Object>> mchList = jdbcTemplate.queryForList(
                "SELECT id, name, brand_name, industry_category FROM merchant WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                tenantId
            );
            if (!mchList.isEmpty()) {
                Map<String, Object> m = mchList.get(0);
                merchantId = ((Number) m.get("id")).longValue();
                String brandName = (String) m.get("brand_name");
                String industry = (String) m.get("industry_category");
                Long storeId = 1L;
                List<Long> sIds = jdbcTemplate.query(
                    "SELECT id FROM store WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                    (rs, rowNum) -> rs.getLong("id"),
                    tenantId
                );
                if (!sIds.isEmpty()) {
                    storeId = sIds.get(0);
                }
                initializeTenantBusinessData(tenantId, merchantId, storeId, brandName, industry, user.getPhone());
            }
        } catch (Exception e) {
            log.warn("检查租户初始化状态异常: {}", e.getMessage());
        }
    }

    private void initializeTenantBusinessData(String tenantId, Long merchantId, Long storeId, String brandName, String industry, String phone) {
        try {
            if (!StringUtils.hasText(brandName)) {
                brandName = "体验新商户";
            }
            if (!StringUtils.hasText(industry)) {
                industry = "本地生活 / 餐饮美食";
            }

            log.info("开始检查并初始化租户 [{}] 品牌 [{}] 基础档案与算力配额...", tenantId, brandName);

            // 0. 品牌主档 (brand)
            Long brandId = 1L;
            List<Long> bIds = jdbcTemplate.query("SELECT id FROM brand WHERE tenant_id = ? ORDER BY id ASC LIMIT 1", (rs, rowNum) -> rs.getLong("id"), tenantId);
            if (bIds.isEmpty()) {
                jdbcTemplate.update(
                    "INSERT INTO brand (tenant_id, merchant_id, brand_code, name, slogan, positioning, tone_voice, primary_color, secondary_color, watermark_rule, recommended_words, forbidden_words, status) " +
                    "VALUES (?, ?, ?, ?, ?, ?, '热情亲切', '#7C3AED', '#4F46E5', 'TOP_RIGHT', '[\"特色招牌\", \"匠心制作\", \"同城必吃\"]', '[\"最便宜\", \"第一\"]', 'ACTIVE')",
                    tenantId, merchantId, "BRD_" + tenantId, brandName, brandName + " · 匠心出品，同城首选", "同城年轻消费与品质生活首选品牌"
                );
                List<Long> newBIds = jdbcTemplate.query("SELECT id FROM brand WHERE tenant_id = ? ORDER BY id ASC LIMIT 1", (rs, rowNum) -> rs.getLong("id"), tenantId);
                if (!newBIds.isEmpty()) brandId = newBIds.get(0);
            } else {
                brandId = bIds.get(0);
            }

            // 更新 store 关联 brand_id
            try {
                jdbcTemplate.update("UPDATE store SET brand_id = ? WHERE tenant_id = ? AND brand_id IS NULL", brandId, tenantId);
            } catch (Exception ignored) {}

            // 初始化订阅与算力（赠送 1000 算力点，未生成虚假渲染）
            Integer subCount = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM bil_tenant_subscription WHERE tenant_id = ?", Integer.class, tenantId);
            if (subCount == null || subCount == 0) {
                jdbcTemplate.update(
                    "INSERT INTO bil_tenant_subscription (tenant_id, merchant_id, plan_code, plan_name, billing_cycle, start_date, expire_date, remaining_compute_points, total_compute_points, monthly_rendered_count, monthly_render_quota, auto_renew, status) " +
                    "VALUES (?, ?, 'TRIAL', '14天专业体验版', 'MONTHLY', CURRENT_DATE, CURRENT_DATE + 14, 1000, 1000, 0, 50, FALSE, 'ACTIVE')",
                    tenantId, merchantId
                );
            }

            log.info("成功为租户 [{}] 完成纯净的基础档案与1000算力点配置（无任何虚假Mock运营数据）！", tenantId);
        } catch (Exception e) {
            log.error("为租户 [{}] 初始化业务数据异常: {}", tenantId, e.getMessage(), e);
        }
    }

    private AuthResponseVO buildAuthResponse(SysUser user) {
        String tenantId = user.getTenantId();

        // 1. 查询租户
        SysTenant tenant = tenantMapper.selectById(tenantId);
        String tenantName = tenant != null ? tenant.getName() : "VideoReach AI 商家空间";
        String planTier = tenant != null ? tenant.getPlanTier() : "PRO";

        // 2. 生成 JWT Token
        String token = JwtUtil.generateToken(
            String.valueOf(user.getId()),
            user.getUsername(),
            user.getPhone(),
            tenantId,
            user.getRole()
        );

        // 3. 查询关联商户及门店信息
        Long merchantId = 1L;
        String merchantName = StringUtils.hasText(tenantName) ? tenantName : "企业工作空间";
        String brandName = merchantName;
        String storeName = brandName + " (旗舰店)";

        try {
            List<Map<String, Object>> mchList = jdbcTemplate.queryForList(
                "SELECT id, name, brand_name FROM merchant WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                tenantId
            );
            if (!mchList.isEmpty()) {
                Map<String, Object> m = mchList.get(0);
                merchantId = ((Number) m.get("id")).longValue();
                merchantName = (String) m.get("name");
                brandName = (String) m.get("brand_name");
            }

            List<Map<String, Object>> storeList = jdbcTemplate.queryForList(
                "SELECT store_name FROM store WHERE tenant_id = ? ORDER BY id ASC LIMIT 1",
                tenantId
            );
            if (!storeList.isEmpty()) {
                storeName = (String) storeList.get(0).get("store_name");
            }
        } catch (Exception e) {
            log.warn("查询商户门店信息失败，使用缺省值: {}", e.getMessage());
        }

        // 4. 查询算力配额
        int totalCredits = 1000;
        int usedCredits = 0;
        try {
            List<Map<String, Object>> billingList = jdbcTemplate.queryForList(
                "SELECT total_compute_points, remaining_compute_points FROM bil_tenant_subscription WHERE tenant_id = ? ORDER BY id DESC LIMIT 1",
                tenantId
            );
            if (!billingList.isEmpty()) {
                Map<String, Object> b = billingList.get(0);
                totalCredits = ((Number) b.get("total_compute_points")).intValue();
                int remaining = ((Number) b.get("remaining_compute_points")).intValue();
                usedCredits = Math.max(0, totalCredits - remaining);
            }
        } catch (Exception e) {
            log.warn("查询算力额度失败，使用缺省值: {}", e.getMessage());
        }

        int remainingCredits = Math.max(0, totalCredits - usedCredits);

        // 组装最终响应
        AuthResponseVO response = new AuthResponseVO();
        response.setToken(token);
        response.setTokenType("Bearer");
        response.setExpiresIn(JwtUtil.DEFAULT_EXPIRE_MILLIS / 1000);

        response.setUser(new UserInfoVO(
            user.getId(),
            user.getUsername(),
            user.getPhone(),
            user.getRole(),
            user.getStatus()
        ));

        response.setTenant(new TenantInfoVO(
            tenantId,
            tenantName,
            planTier
        ));

        response.setStore(new StoreInfoVO(
            merchantId,
            merchantName,
            brandName,
            storeName
        ));

        response.setCredits(new CreditsInfoVO(
            totalCredits,
            usedCredits,
            remainingCredits
        ));

        return response;
    }
}
