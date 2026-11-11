package com.videoreach.system.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.system.domain.*;
import com.videoreach.system.dto.*;
import com.videoreach.system.repository.*;
import com.videoreach.system.vo.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RbacApplicationService {

    private static final Logger log = LoggerFactory.getLogger(RbacApplicationService.class);

    private final SysUserMapper userMapper;
    private final SysRoleMapper roleMapper;
    private final SysMenuMapper menuMapper;
    private final SysUserRoleMapper userRoleMapper;
    private final SysRoleMenuMapper roleMenuMapper;
    private final PasswordEncoder passwordEncoder;

    public RbacApplicationService(
            SysUserMapper userMapper,
            SysRoleMapper roleMapper,
            SysMenuMapper menuMapper,
            SysUserRoleMapper userRoleMapper,
            SysRoleMenuMapper roleMenuMapper,
            PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.roleMapper = roleMapper;
        this.menuMapper = menuMapper;
        this.userRoleMapper = userRoleMapper;
        this.roleMenuMapper = roleMenuMapper;
        this.passwordEncoder = passwordEncoder;
    }

    private String resolveTenant(String tenantId) {
        String ctxTenant = TenantContext.getTenantId();
        if (StringUtils.hasText(ctxTenant) && !"tenant_default".equals(ctxTenant)) {
            return ctxTenant;
        }
        if (StringUtils.hasText(tenantId) && !"tenant_default".equals(tenantId)) {
            return tenantId;
        }
        return StringUtils.hasText(ctxTenant) ? ctxTenant : "tenant_default";
    }

    // ==========================================
    // 1. 用户管理 (User Management)
    // ==========================================

    public List<SysUserItemVO> listUsers(String tenantId, String keyword, String role, String status) {
        String tId = resolveTenant(tenantId);
        LambdaQueryWrapper<SysUser> query = new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getTenantId, tId);

        if (StringUtils.hasText(role) && !"ALL".equalsIgnoreCase(role)) {
            query.eq(SysUser::getRole, role);
        }
        if (StringUtils.hasText(status) && !"ALL".equalsIgnoreCase(status)) {
            query.eq(SysUser::getStatus, status);
        }
        if (StringUtils.hasText(keyword)) {
            String kw = keyword.trim();
            query.and(w -> w.like(SysUser::getUsername, kw).or().like(SysUser::getPhone, kw));
        }

        query.orderByDesc(SysUser::getCreatedAt);
        List<SysUser> users = userMapper.selectList(query);

        // 获取租户下所有角色以便映射
        List<SysRole> allRoles = roleMapper.selectList(new LambdaQueryWrapper<SysRole>().eq(SysRole::getTenantId, tId));
        Map<Long, SysRole> roleMap = allRoles.stream().collect(Collectors.toMap(SysRole::getId, r -> r, (a, b) -> a));
        Map<String, SysRole> roleCodeMap = allRoles.stream().collect(Collectors.toMap(SysRole::getRoleCode, r -> r, (a, b) -> a));

        List<SysUserItemVO> vos = new ArrayList<>();
        for (SysUser u : users) {
            SysUserItemVO vo = new SysUserItemVO();
            vo.setId(u.getId());
            vo.setTenantId(u.getTenantId());
            vo.setUsername(u.getUsername());
            vo.setPhone(u.getPhone());
            vo.setRole(u.getRole());
            vo.setStatus(u.getStatus());
            vo.setCreatedAt(u.getCreatedAt());
            vo.setUpdatedAt(u.getUpdatedAt());

            // 查询用户关联角色
            List<SysUserRole> urList = userRoleMapper.selectList(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, u.getId()));
            List<Long> roleIds = urList.stream().map(SysUserRole::getRoleId).collect(Collectors.toList());
            List<SysRoleVO> roleVOs = new ArrayList<>();
            List<String> roleNames = new ArrayList<>();

            for (Long rId : roleIds) {
                SysRole r = roleMap.get(rId);
                if (r != null) {
                    SysRoleVO rvo = toRoleVO(r);
                    roleVOs.add(rvo);
                    roleNames.add(r.getRoleName());
                }
            }

            // 如果关联表为空但 sys_user.role 有值，补充回退主角色
            if (roleVOs.isEmpty() && StringUtils.hasText(u.getRole())) {
                SysRole r = roleCodeMap.get(u.getRole());
                if (r != null) {
                    roleVOs.add(toRoleVO(r));
                    roleNames.add(r.getRoleName());
                    roleIds.add(r.getId());
                } else {
                    roleNames.add("MERCHANT_ADMIN".equals(u.getRole()) ? "企业管理员" : u.getRole());
                }
            }

            vo.setRoleIds(roleIds);
            vo.setRoles(roleVOs);
            vo.setRoleNames(String.join(", ", roleNames));
            vos.add(vo);
        }
        return vos;
    }

    public SysUserItemVO getUserById(String tenantId, Long id) {
        String tId = resolveTenant(tenantId);
        SysUser user = userMapper.selectById(id);
        if (user == null || !tId.equals(user.getTenantId())) {
            throw new BusinessException(404, "指定用户不存在或无权访问");
        }

        List<SysUserItemVO> list = listUsers(tId, user.getUsername(), null, null);
        return list.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }

    public String getOperatorRole() {
        String role = TenantContext.getRole();
        if (StringUtils.hasText(role)) {
            return role.trim();
        }
        String userIdStr = TenantContext.getUserId();
        if (StringUtils.hasText(userIdStr)) {
            try {
                SysUser user = userMapper.selectById(Long.valueOf(userIdStr));
                if (user != null && StringUtils.hasText(user.getRole())) {
                    return user.getRole().trim();
                }
            } catch (Exception ignored) {}
        }
        return "MERCHANT_ADMIN";
    }

    /**
     * 根据当前登录操作人的角色等级获取可分配的角色列表：
     * 1. 系统管理员：可添加企业管理员 (MERCHANT_ADMIN) 及门店运营员 (STORE_OPERATOR)
     * 2. 企业管理员：仅有权添加门店运营员 (STORE_OPERATOR)
     * 3. 门店运营员：无权创建用户
     */
    public List<SysRoleVO> getAssignableRoles(String tenantId) {
        String operatorRole = getOperatorRole();
        List<SysRoleVO> allRoles = listRoles(tenantId);

        if ("SYSTEM_ADMIN".equalsIgnoreCase(operatorRole)) {
            return allRoles.stream()
                    .filter(r -> "MERCHANT_ADMIN".equalsIgnoreCase(r.getRoleCode()) || "STORE_OPERATOR".equalsIgnoreCase(r.getRoleCode()))
                    .collect(Collectors.toList());
        } else if ("MERCHANT_ADMIN".equalsIgnoreCase(operatorRole)) {
            return allRoles.stream()
                    .filter(r -> "STORE_OPERATOR".equalsIgnoreCase(r.getRoleCode()))
                    .collect(Collectors.toList());
        } else {
            return Collections.emptyList();
        }
    }

    @Transactional
    public SysUserItemVO createUser(String tenantId, CreateUserDTO dto) {
        String tId = resolveTenant(tenantId);
        String operatorRole = getOperatorRole();

        // 1. 操作权限边界校验
        if ("STORE_OPERATOR".equalsIgnoreCase(operatorRole)) {
            throw new BusinessException(403, "门店运营员无权创建新账号");
        }

        // 解析需要赋予的目标角色
        List<Long> targetRoleIds = new ArrayList<>();
        if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
            targetRoleIds.addAll(dto.getRoleIds());
        }

        List<SysRole> targetRoles = targetRoleIds.isEmpty()
                ? Collections.emptyList()
                : roleMapper.selectBatchIds(targetRoleIds);

        String targetRoleCode = dto.getRole();
        if (targetRoles.isEmpty() && StringUtils.hasText(targetRoleCode)) {
            SysRole r = roleMapper.selectOne(new LambdaQueryWrapper<SysRole>()
                    .eq(SysRole::getTenantId, tId)
                    .eq(SysRole::getRoleCode, targetRoleCode)
                    .last("LIMIT 1"));
            if (r != null) {
                targetRoles = List.of(r);
                targetRoleIds.add(r.getId());
            }
        }

        // 缺省角色解析
        if (targetRoles.isEmpty()) {
            String defaultCode = "SYSTEM_ADMIN".equalsIgnoreCase(operatorRole) ? "MERCHANT_ADMIN" : "STORE_OPERATOR";
            SysRole r = roleMapper.selectOne(new LambdaQueryWrapper<SysRole>()
                    .eq(SysRole::getTenantId, tId)
                    .eq(SysRole::getRoleCode, defaultCode)
                    .last("LIMIT 1"));
            if (r != null) {
                targetRoles = List.of(r);
                targetRoleIds.add(r.getId());
                targetRoleCode = defaultCode;
            } else {
                targetRoleCode = defaultCode;
            }
        } else {
            targetRoleCode = targetRoles.get(0).getRoleCode();
        }

        // 2. 强校验等级边界：
        // 系统管理员可以添加企业管理员、门店运营员
        // 企业管理员仅可以添加门店运营员
        if ("MERCHANT_ADMIN".equalsIgnoreCase(operatorRole)) {
            for (SysRole tr : targetRoles) {
                if ("SYSTEM_ADMIN".equalsIgnoreCase(tr.getRoleCode()) || "MERCHANT_ADMIN".equalsIgnoreCase(tr.getRoleCode())) {
                    throw new BusinessException(403, "企业管理员仅有权添加【门店运营员】，不可添加企业管理员或系统管理员");
                }
            }
            if ("SYSTEM_ADMIN".equalsIgnoreCase(targetRoleCode) || "MERCHANT_ADMIN".equalsIgnoreCase(targetRoleCode)) {
                throw new BusinessException(403, "企业管理员仅有权添加【门店运营员】，不可添加企业管理员或系统管理员");
            }
        }

        // 检查手机号冲突 (同一个租户内手机号唯一)
        Long count = userMapper.selectCount(new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getTenantId, tId)
                .eq(SysUser::getPhone, dto.getPhone().trim()));
        if (count != null && count > 0) {
            throw new BusinessException(400, "该手机号在当前企业已存在，请勿重复创建");
        }

        OffsetDateTime now = OffsetDateTime.now();
        SysUser user = new SysUser();
        user.setTenantId(tId);
        user.setUsername(dto.getUsername().trim());
        user.setPhone(dto.getPhone().trim());
        String rawPassword = StringUtils.hasText(dto.getPassword()) ? dto.getPassword().trim() : "123456";
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setRole(targetRoleCode);
        user.setStatus(StringUtils.hasText(dto.getStatus()) ? dto.getStatus() : "ACTIVE");
        user.setCreatedAt(now);
        user.setUpdatedAt(now);
        userMapper.insert(user);

        // 绑定角色
        for (Long rId : targetRoleIds) {
            SysUserRole ur = new SysUserRole(tId, user.getId(), rId);
            userRoleMapper.insert(ur);
        }

        return getUserById(tId, user.getId());
    }

    @Transactional
    public SysUserItemVO updateUser(String tenantId, Long id, UpdateUserDTO dto) {
        String tId = resolveTenant(tenantId);
        SysUser user = userMapper.selectById(id);
        if (user == null || !tId.equals(user.getTenantId())) {
            throw new BusinessException(404, "用户不存在");
        }

        // 权限校验：企业管理员不能修改系统管理员，也不能赋予系统管理员或企业管理员角色
        String operatorRole = getOperatorRole();
        if ("MERCHANT_ADMIN".equalsIgnoreCase(operatorRole)) {
            if ("SYSTEM_ADMIN".equalsIgnoreCase(user.getRole())) {
                throw new BusinessException(403, "企业管理员无权修改系统管理员账号");
            }
            if (dto.getRoleIds() != null && !dto.getRoleIds().isEmpty()) {
                List<SysRole> roles = roleMapper.selectBatchIds(dto.getRoleIds());
                for (SysRole r : roles) {
                    if ("SYSTEM_ADMIN".equalsIgnoreCase(r.getRoleCode()) || "MERCHANT_ADMIN".equalsIgnoreCase(r.getRoleCode())) {
                        throw new BusinessException(403, "企业管理员仅有权管理【门店运营员】，不可赋予企业管理员或系统管理员角色");
                    }
                }
            }
            if ("SYSTEM_ADMIN".equalsIgnoreCase(dto.getRole()) || "MERCHANT_ADMIN".equalsIgnoreCase(dto.getRole())) {
                throw new BusinessException(403, "企业管理员仅有权管理【门店运营员】，不可赋予企业管理员或系统管理员角色");
            }
        }

        if (StringUtils.hasText(dto.getUsername())) {
            user.setUsername(dto.getUsername().trim());
        }
        if (StringUtils.hasText(dto.getPhone())) {
            user.setPhone(dto.getPhone().trim());
        }
        if (StringUtils.hasText(dto.getRole())) {
            user.setRole(dto.getRole());
        }
        if (StringUtils.hasText(dto.getStatus())) {
            user.setStatus(dto.getStatus());
        }
        user.setUpdatedAt(OffsetDateTime.now());
        userMapper.updateById(user);

        // 更新角色关联
        if (dto.getRoleIds() != null) {
            userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, id));
            for (Long rId : dto.getRoleIds()) {
                userRoleMapper.insert(new SysUserRole(tId, id, rId));
            }
        }

        return getUserById(tId, id);
    }

    public void updateUserStatus(String tenantId, Long id, String status) {
        String tId = resolveTenant(tenantId);
        SysUser user = userMapper.selectById(id);
        if (user == null || !tId.equals(user.getTenantId())) {
            throw new BusinessException(404, "用户不存在");
        }
        if ("SYSTEM_ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new BusinessException(400, "系统管理员账号状态不可修改");
        }
        String operatorRole = getOperatorRole();
        if ("MERCHANT_ADMIN".equalsIgnoreCase(operatorRole) && "MERCHANT_ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new BusinessException(403, "企业管理员无权修改同级或上级管理员状态");
        }
        user.setStatus(status);
        user.setUpdatedAt(OffsetDateTime.now());
        userMapper.updateById(user);
    }

    public void resetPassword(String tenantId, Long id, String newPassword) {
        String tId = resolveTenant(tenantId);
        SysUser user = userMapper.selectById(id);
        if (user == null || !tId.equals(user.getTenantId())) {
            throw new BusinessException(404, "用户不存在");
        }
        String operatorRole = getOperatorRole();
        if ("MERCHANT_ADMIN".equalsIgnoreCase(operatorRole) && "SYSTEM_ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new BusinessException(403, "企业管理员无权重置系统管理员密码");
        }
        String pwd = StringUtils.hasText(newPassword) ? newPassword.trim() : "123456";
        user.setPasswordHash(passwordEncoder.encode(pwd));
        user.setUpdatedAt(OffsetDateTime.now());
        userMapper.updateById(user);
    }

    @Transactional
    public void deleteUser(String tenantId, Long id) {
        String tId = resolveTenant(tenantId);
        SysUser user = userMapper.selectById(id);
        if (user == null || !tId.equals(user.getTenantId())) {
            throw new BusinessException(404, "用户不存在");
        }
        if ("SYSTEM_ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new BusinessException(400, "系统管理员账号受系统级保护，不可删除");
        }
        String operatorRole = getOperatorRole();
        if ("MERCHANT_ADMIN".equalsIgnoreCase(operatorRole) && "MERCHANT_ADMIN".equalsIgnoreCase(user.getRole())) {
            throw new BusinessException(403, "企业管理员无权删除企业管理员账号");
        }
        userRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, id));
        userMapper.deleteById(id);
    }

    // ==========================================
    // 2. 角色管理 (Role Management)
    // ==========================================

    public List<SysRoleVO> listRoles(String tenantId) {
        String tId = resolveTenant(tenantId);
        ensureDefaultRoles(tId);

        List<SysRole> roles = roleMapper.selectList(
                new LambdaQueryWrapper<SysRole>()
                        .eq(SysRole::getTenantId, tId)
                        .in(SysRole::getRoleCode, List.of("SYSTEM_ADMIN", "MERCHANT_ADMIN", "STORE_OPERATOR"))
                        .orderByAsc(SysRole::getId)
        );

        List<SysRoleVO> vos = new ArrayList<>();
        for (SysRole r : roles) {
            SysRoleVO vo = toRoleVO(r);
            // 统计该角色绑定用户数
            Long uCount = userRoleMapper.selectCount(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getRoleId, r.getId()));
            vo.setUserCount(uCount != null ? uCount.intValue() : 0);

            // 查询该角色拥有的菜单 ID 列表
            List<SysRoleMenu> rms = roleMenuMapper.selectList(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, r.getId()));
            vo.setMenuIds(rms.stream().map(SysRoleMenu::getMenuId).collect(Collectors.toList()));

            vos.add(vo);
        }
        return vos;
    }

    public SysRoleVO getRoleById(String tenantId, Long id) {
        String tId = resolveTenant(tenantId);
        SysRole role = roleMapper.selectById(id);
        if (role == null || !tId.equals(role.getTenantId())) {
            throw new BusinessException(404, "角色不存在");
        }
        SysRoleVO vo = toRoleVO(role);
        List<SysRoleMenu> rms = roleMenuMapper.selectList(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, id));
        vo.setMenuIds(rms.stream().map(SysRoleMenu::getMenuId).collect(Collectors.toList()));
        return vo;
    }

    @Transactional
    public SysRoleVO createRole(String tenantId, CreateRoleDTO dto) {
        throw new BusinessException(400, "系统角色体系已规范化锁定为【系统管理员】、【企业管理员】、【门店运营员】三个角色，不可新增其他角色");
    }

    @Transactional
    public SysRoleVO updateRole(String tenantId, Long id, UpdateRoleDTO dto) {
        String tId = resolveTenant(tenantId);
        SysRole role = roleMapper.selectById(id);
        if (role == null || !tId.equals(role.getTenantId())) {
            throw new BusinessException(404, "角色不存在");
        }

        if (StringUtils.hasText(dto.getRoleName())) {
            role.setRoleName(dto.getRoleName().trim());
        }
        if (dto.getDescription() != null) {
            role.setDescription(dto.getDescription());
        }
        if (StringUtils.hasText(dto.getStatus())) {
            role.setStatus(dto.getStatus());
        }
        role.setUpdatedAt(OffsetDateTime.now());
        roleMapper.updateById(role);

        if (dto.getMenuIds() != null) {
            assignRoleMenus(tId, id, dto.getMenuIds());
        }

        return getRoleById(tId, id);
    }

    @Transactional
    public void deleteRole(String tenantId, Long id) {
        throw new BusinessException(400, "系统核心内置角色不允许删除");
    }

    @Transactional
    public void assignRoleMenus(String tenantId, Long roleId, List<Long> menuIds) {
        String tId = resolveTenant(tenantId);
        SysRole role = roleMapper.selectById(roleId);
        if (role == null || !tId.equals(role.getTenantId())) {
            throw new BusinessException(404, "角色不存在");
        }

        // 清空已有权限
        roleMenuMapper.delete(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, roleId));

        // 重新分配
        if (menuIds != null && !menuIds.isEmpty()) {
            for (Long mId : menuIds) {
                if (mId != null && mId > 0) {
                    roleMenuMapper.insert(new SysRoleMenu(roleId, mId));
                }
            }
        }
        log.info("租户 [{}] 成功为角色 [{}] 分配 {} 项菜单权限", tId, role.getRoleName(), menuIds != null ? menuIds.size() : 0);
    }

    public List<Long> getRoleMenuIds(String tenantId, Long roleId) {
        String tId = resolveTenant(tenantId);
        SysRole role = roleMapper.selectById(roleId);
        if (role == null || !tId.equals(role.getTenantId())) {
            throw new BusinessException(404, "角色不存在");
        }
        List<SysRoleMenu> list = roleMenuMapper.selectList(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getRoleId, roleId));
        return list.stream().map(SysRoleMenu::getMenuId).collect(Collectors.toList());
    }

    // ==========================================
    // 3. 菜单管理 (Menu Management)
    // ==========================================

    public List<SysMenuVO> listMenus() {
        List<SysMenu> list = menuMapper.selectList(
                new LambdaQueryWrapper<SysMenu>().orderByAsc(SysMenu::getSortOrder)
        );
        return list.stream().map(this::toMenuVO).collect(Collectors.toList());
    }

    public List<SysMenuVO> getMenuTree() {
        List<SysMenuVO> all = listMenus();
        Map<Long, List<SysMenuVO>> childrenMap = new HashMap<>();
        List<SysMenuVO> roots = new ArrayList<>();

        for (SysMenuVO m : all) {
            Long pId = m.getParentId() != null ? m.getParentId() : 0L;
            if (pId == 0L) {
                roots.add(m);
            } else {
                childrenMap.computeIfAbsent(pId, k -> new ArrayList<>()).add(m);
            }
        }

        for (SysMenuVO r : roots) {
            r.setChildren(childrenMap.getOrDefault(r.getId(), new ArrayList<>()));
        }
        return roots;
    }

    public SysMenuVO createMenu(CreateMenuDTO dto) {
        // 校验编码唯一
        Long exists = menuMapper.selectCount(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getMenuCode, dto.getMenuCode().trim()));
        if (exists != null && exists > 0) {
            throw new BusinessException(400, "菜单标识已存在");
        }

        OffsetDateTime now = OffsetDateTime.now();
        SysMenu m = new SysMenu();
        m.setParentId(dto.getParentId() != null ? dto.getParentId() : 0L);
        m.setMenuName(dto.getMenuName().trim());
        m.setMenuCode(dto.getMenuCode().trim());
        m.setPath(dto.getPath());
        m.setComponent(dto.getComponent());
        m.setIcon(dto.getIcon());
        m.setSortOrder(dto.getSortOrder() != null ? dto.getSortOrder() : 0);
        m.setMenuType(StringUtils.hasText(dto.getMenuType()) ? dto.getMenuType() : "MENU");
        m.setPermissionTag(dto.getPermissionTag());
        m.setStatus(StringUtils.hasText(dto.getStatus()) ? dto.getStatus() : "ACTIVE");
        m.setCreatedAt(now);
        m.setUpdatedAt(now);
        menuMapper.insert(m);

        return toMenuVO(m);
    }

    public SysMenuVO updateMenu(Long id, UpdateMenuDTO dto) {
        SysMenu m = menuMapper.selectById(id);
        if (m == null) {
            throw new BusinessException(404, "菜单不存在");
        }
        if (dto.getParentId() != null) m.setParentId(dto.getParentId());
        if (StringUtils.hasText(dto.getMenuName())) m.setMenuName(dto.getMenuName().trim());
        if (StringUtils.hasText(dto.getMenuCode())) m.setMenuCode(dto.getMenuCode().trim());
        if (dto.getPath() != null) m.setPath(dto.getPath());
        if (dto.getComponent() != null) m.setComponent(dto.getComponent());
        if (dto.getIcon() != null) m.setIcon(dto.getIcon());
        if (dto.getSortOrder() != null) m.setSortOrder(dto.getSortOrder());
        if (StringUtils.hasText(dto.getMenuType())) m.setMenuType(dto.getMenuType());
        if (dto.getPermissionTag() != null) m.setPermissionTag(dto.getPermissionTag());
        if (StringUtils.hasText(dto.getStatus())) m.setStatus(dto.getStatus());
        m.setUpdatedAt(OffsetDateTime.now());
        menuMapper.updateById(m);

        return toMenuVO(m);
    }

    @Transactional
    public void deleteMenu(Long id) {
        SysMenu m = menuMapper.selectById(id);
        if (m == null) return;

        // 校验是否有子菜单
        Long childCount = menuMapper.selectCount(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getParentId, id));
        if (childCount != null && childCount > 0) {
            throw new BusinessException(400, "该菜单下存在子菜单项，无法直接删除");
        }

        roleMenuMapper.delete(new LambdaQueryWrapper<SysRoleMenu>().eq(SysRoleMenu::getMenuId, id));
        menuMapper.deleteById(id);
    }

    /**
     * 获取当前用户有权访问的菜单编码列表
     */
    public List<String> getUserPermittedMenuCodes(String tenantId, Long userId) {
        String tId = resolveTenant(tenantId);
        SysUser user = userMapper.selectById(userId);
        if (user == null) {
            return Collections.emptyList();
        }

        // 如果是租户主管理员，默认拥有全量菜单
        if ("MERCHANT_ADMIN".equalsIgnoreCase(user.getRole())) {
            List<SysMenu> all = menuMapper.selectList(new LambdaQueryWrapper<SysMenu>().eq(SysMenu::getStatus, "ACTIVE"));
            return all.stream().map(SysMenu::getMenuCode).collect(Collectors.toList());
        }

        // 联合查询用户拥有的所有菜单
        List<SysMenu> userMenus = menuMapper.selectMenusByUserId(userId);
        return userMenus.stream().map(SysMenu::getMenuCode).distinct().collect(Collectors.toList());
    }

    // ==========================================
    // 内部转换与默认角色自愈
    // ==========================================

    private SysRoleVO toRoleVO(SysRole r) {
        SysRoleVO vo = new SysRoleVO();
        vo.setId(r.getId());
        vo.setTenantId(r.getTenantId());
        vo.setRoleCode(r.getRoleCode());
        vo.setRoleName(r.getRoleName());
        vo.setDescription(r.getDescription());
        vo.setStatus(r.getStatus());
        vo.setIsSystem(r.getIsSystem());
        vo.setCreatedAt(r.getCreatedAt());
        vo.setUpdatedAt(r.getUpdatedAt());
        return vo;
    }

    private SysMenuVO toMenuVO(SysMenu m) {
        SysMenuVO vo = new SysMenuVO();
        vo.setId(m.getId());
        vo.setParentId(m.getParentId());
        vo.setMenuName(m.getMenuName());
        vo.setMenuCode(m.getMenuCode());
        vo.setPath(m.getPath());
        vo.setComponent(m.getComponent());
        vo.setIcon(m.getIcon());
        vo.setSortOrder(m.getSortOrder());
        vo.setMenuType(m.getMenuType());
        vo.setPermissionTag(m.getPermissionTag());
        vo.setStatus(m.getStatus());
        vo.setCreatedAt(m.getCreatedAt());
        vo.setUpdatedAt(m.getUpdatedAt());
        return vo;
    }

    public void ensureDefaultRoles(String tenantId) {
        ensureDefaultRoles(tenantId, null);
    }

    public void ensureDefaultRoles(String tenantId, Long userId) {
        // 清理任何历史多余角色，确保全局仅存在 3 个标准角色
        roleMapper.delete(new LambdaQueryWrapper<SysRole>()
                .eq(SysRole::getTenantId, tenantId)
                .notIn(SysRole::getRoleCode, List.of("SYSTEM_ADMIN", "MERCHANT_ADMIN", "STORE_OPERATOR")));

        OffsetDateTime now = OffsetDateTime.now();
        List<SysMenu> allMenus = menuMapper.selectList(null);
        Map<String, Long> menuMap = allMenus.stream().collect(Collectors.toMap(SysMenu::getMenuCode, SysMenu::getId, (a, b) -> a));

        List<String> operatorCodes = List.of(
            "overview", "merchants", "merchant:base", "merchant:brand", "merchant:store", 
            "merchant:product", "merchant:audience", "merchant:context", "knowledge", 
            "knowledge:docs", "knowledge:rag", "topics", "topics:wizard", "topics:hub", 
            "topics:calendar", "script", "media", "render", "review", "publishing", 
            "analytics", "optimization", "leads"
        );

        List<SysRole> canonicalPresets = List.of(
            createPresetRole(tenantId, "SYSTEM_ADMIN", "系统管理员", "平台总系统管理员，拥有全平台全局管理权限，可创建与管理各企业管理员。", true, now),
            createPresetRole(tenantId, "MERCHANT_ADMIN", "企业管理员", "企业空间最高管理者，拥有企业全部业务运营权限，可创建与管理下属门店运营员。", true, now),
            createPresetRole(tenantId, "STORE_OPERATOR", "门店运营员", "门店一线运营人员，负责日常短视频策划、素材管理、分发排期与客户线索跟进转化。", true, now)
        );

        SysRole adminRole = null;
        for (SysRole preset : canonicalPresets) {
            SysRole existing = roleMapper.selectOne(new LambdaQueryWrapper<SysRole>()
                    .eq(SysRole::getTenantId, tenantId)
                    .eq(SysRole::getRoleCode, preset.getRoleCode())
                    .last("LIMIT 1"));
            Long rId;
            if (existing == null) {
                roleMapper.insert(preset);
                rId = preset.getId();
            } else {
                rId = existing.getId();
                existing.setRoleName(preset.getRoleName());
                existing.setDescription(preset.getDescription());
                existing.setIsSystem(true);
                existing.setStatus("ACTIVE");
                existing.setUpdatedAt(now);
                roleMapper.updateById(existing);
            }

            if ("MERCHANT_ADMIN".equals(preset.getRoleCode())) {
                adminRole = existing != null ? existing : preset;
            }

            // 绑定菜单
            List<Long> targetMenuIds = new ArrayList<>();
            if ("SYSTEM_ADMIN".equals(preset.getRoleCode()) || "MERCHANT_ADMIN".equals(preset.getRoleCode())) {
                targetMenuIds = allMenus.stream().map(SysMenu::getId).collect(Collectors.toList());
            } else {
                for (String c : operatorCodes) {
                    Long mId = menuMap.get(c);
                    if (mId != null) targetMenuIds.add(mId);
                }
            }

            for (Long mId : targetMenuIds) {
                Long cnt = roleMenuMapper.selectCount(new LambdaQueryWrapper<SysRoleMenu>()
                        .eq(SysRoleMenu::getRoleId, rId)
                        .eq(SysRoleMenu::getMenuId, mId));
                if (cnt == null || cnt == 0) {
                    roleMenuMapper.insert(new SysRoleMenu(rId, mId));
                }
            }
        }

        // 若传入了用户ID，确保该用户关联到企业管理员角色
        if (userId != null && adminRole != null && adminRole.getId() != null) {
            Long urCount = userRoleMapper.selectCount(new LambdaQueryWrapper<SysUserRole>()
                    .eq(SysUserRole::getUserId, userId)
                    .eq(SysUserRole::getRoleId, adminRole.getId()));
            if (urCount == null || urCount == 0) {
                userRoleMapper.insert(new SysUserRole(tenantId, userId, adminRole.getId()));
            }
        }
    }

    private SysRole createPresetRole(String tenantId, String code, String name, String desc, boolean isSys, OffsetDateTime now) {
        SysRole r = new SysRole();
        r.setTenantId(tenantId);
        r.setRoleCode(code);
        r.setRoleName(name);
        r.setDescription(desc);
        r.setStatus("ACTIVE");
        r.setIsSystem(isSys);
        r.setCreatedAt(now);
        r.setUpdatedAt(now);
        return r;
    }
}
