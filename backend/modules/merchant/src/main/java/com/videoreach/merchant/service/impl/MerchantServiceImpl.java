package com.videoreach.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.merchant.domain.Merchant;
import com.videoreach.merchant.domain.MerchantAuditLog;
import com.videoreach.merchant.domain.MerchantStatus;
import com.videoreach.merchant.domain.ProfileCompletenessCalculator;
import com.videoreach.merchant.dto.ChangeMerchantStatusDTO;
import com.videoreach.merchant.dto.CreateMerchantDTO;
import com.videoreach.merchant.dto.MerchantCompletenessVO;
import com.videoreach.merchant.dto.MerchantDetailVO;
import com.videoreach.merchant.dto.MerchantQueryDTO;
import com.videoreach.merchant.dto.UpdateMerchantDTO;
import com.videoreach.merchant.repository.MerchantAuditLogMapper;
import com.videoreach.merchant.repository.MerchantMapper;
import com.videoreach.merchant.service.MerchantService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MerchantServiceImpl implements MerchantService {

    private static final Logger log = LoggerFactory.getLogger(MerchantServiceImpl.class);

    private final MerchantMapper merchantMapper;
    private final MerchantAuditLogMapper auditLogMapper;
    private final ObjectMapper objectMapper;

    public MerchantServiceImpl(MerchantMapper merchantMapper,
                               MerchantAuditLogMapper auditLogMapper,
                               ObjectMapper objectMapper) {
        this.merchantMapper = merchantMapper;
        this.auditLogMapper = auditLogMapper;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantDetailVO createMerchant(CreateMerchantDTO dto) {
        String tenantId = TenantContext.getTenantId();

        Merchant merchant = new Merchant();
        merchant.setTenantId(tenantId);
        merchant.setName(dto.getName());
        merchant.setDisplayName(StringUtils.hasText(dto.getDisplayName()) ? dto.getDisplayName() : dto.getName());
        merchant.setBrandName(dto.getBrandName());
        merchant.setIndustryCategory(dto.getIndustryCategory());
        merchant.setIndustrySubCategory(dto.getIndustrySubCategory());
        merchant.setCountryCode(StringUtils.hasText(dto.getCountryCode()) ? dto.getCountryCode() : "CN");
        merchant.setCity(dto.getCity());
        merchant.setAddress(dto.getAddress());
        merchant.setDefaultTimezone(StringUtils.hasText(dto.getDefaultTimezone()) ? dto.getDefaultTimezone() : "Asia/Shanghai");
        merchant.setDefaultCurrency(StringUtils.hasText(dto.getDefaultCurrency()) ? dto.getDefaultCurrency() : "CNY");
        merchant.setDefaultLocale(StringUtils.hasText(dto.getDefaultLocale()) ? dto.getDefaultLocale() : "zh-CN");
        merchant.setContactName(dto.getContactName());
        merchant.setContactPhone(dto.getContactPhone());
        merchant.setContactEmail(dto.getContactEmail());
        merchant.setDescription(dto.getDescription());
        merchant.setLogoUrl(dto.getLogoUrl());
        merchant.setBusinessLicenseNo(dto.getBusinessLicenseNo());

        // 生成规范编号 MCH-xxxx
        String code = "MCH-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        merchant.setMerchantCode(code);
        merchant.setStatus(MerchantStatus.ACTIVE.name());
        merchant.setIsDeleted(0);
        merchant.setCreatedAt(OffsetDateTime.now());
        merchant.setUpdatedAt(OffsetDateTime.now());

        // 计算完整度
        var calcResult = ProfileCompletenessCalculator.calculate(merchant);
        merchant.setCompletenessScore(calcResult.score());
        merchant.setMissingItems(toJson(calcResult.missingItems()));

        merchantMapper.insert(merchant);

        // 记录审计日志
        recordAuditLog(merchant.getId(), "CREATE", null, null, "新建商家档案: " + merchant.getName());

        log.info("成功创建商家: id={}, code={}, name={}, tenantId={}", merchant.getId(), merchant.getMerchantCode(), merchant.getName(), tenantId);
        return toDetailVO(merchant);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantDetailVO updateMerchant(Long id, UpdateMerchantDTO dto) {
        Merchant merchant = getMerchantEntity(id);

        if (dto.getName() != null) merchant.setName(dto.getName());
        if (dto.getDisplayName() != null) merchant.setDisplayName(dto.getDisplayName());
        if (dto.getBrandName() != null) merchant.setBrandName(dto.getBrandName());
        if (dto.getIndustryCategory() != null) merchant.setIndustryCategory(dto.getIndustryCategory());
        if (dto.getIndustrySubCategory() != null) merchant.setIndustrySubCategory(dto.getIndustrySubCategory());
        if (dto.getCountryCode() != null) merchant.setCountryCode(dto.getCountryCode());
        if (dto.getCity() != null) merchant.setCity(dto.getCity());
        if (dto.getAddress() != null) merchant.setAddress(dto.getAddress());
        if (dto.getDefaultTimezone() != null) merchant.setDefaultTimezone(dto.getDefaultTimezone());
        if (dto.getDefaultCurrency() != null) merchant.setDefaultCurrency(dto.getDefaultCurrency());
        if (dto.getDefaultLocale() != null) merchant.setDefaultLocale(dto.getDefaultLocale());
        if (dto.getContactName() != null) merchant.setContactName(dto.getContactName());
        if (dto.getContactPhone() != null) merchant.setContactPhone(dto.getContactPhone());
        if (dto.getContactEmail() != null) merchant.setContactEmail(dto.getContactEmail());
        if (dto.getDescription() != null) merchant.setDescription(dto.getDescription());
        if (dto.getLogoUrl() != null) merchant.setLogoUrl(dto.getLogoUrl());
        if (dto.getBusinessLicenseNo() != null) merchant.setBusinessLicenseNo(dto.getBusinessLicenseNo());

        merchant.setUpdatedAt(OffsetDateTime.now());

        // 重新计算资料完整度
        var calcResult = ProfileCompletenessCalculator.calculate(merchant);
        merchant.setCompletenessScore(calcResult.score());
        merchant.setMissingItems(toJson(calcResult.missingItems()));

        merchantMapper.updateById(merchant);

        recordAuditLog(merchant.getId(), "UPDATE", null, null, "更新商家基础资料");

        return toDetailVO(merchant);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantDetailVO changeStatus(Long id, ChangeMerchantStatusDTO dto) {
        Merchant merchant = getMerchantEntity(id);
        String currentStatusStr = merchant.getStatus();
        MerchantStatus currentStatus;
        try {
            currentStatus = MerchantStatus.valueOf(currentStatusStr);
        } catch (IllegalArgumentException e) {
            currentStatus = MerchantStatus.ACTIVE;
        }

        MerchantStatus targetStatus;
        try {
            targetStatus = MerchantStatus.valueOf(dto.getStatus().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BusinessException(400, "非法目标状态: " + dto.getStatus());
        }

        if (!currentStatus.canTransitionTo(targetStatus)) {
            throw new BusinessException(400, String.format("商家当前状态[%s]不允许流转至[%s]",
                    currentStatus.getDescription(), targetStatus.getDescription()));
        }

        merchant.setStatus(targetStatus.name());
        merchant.setUpdatedAt(OffsetDateTime.now());
        merchantMapper.updateById(merchant);

        String note = StringUtils.hasText(dto.getReason()) ? " 原因: " + dto.getReason() : "";
        recordAuditLog(merchant.getId(), "STATUS_CHANGE", "status", currentStatus.name(),
                targetStatus.name() + " (" + targetStatus.getDescription() + ")" + note);

        return toDetailVO(merchant);
    }

    @Override
    public MerchantDetailVO getMerchantById(Long id) {
        Merchant merchant = getMerchantEntity(id);
        return toDetailVO(merchant);
    }

    @Override
    public Page<MerchantDetailVO> pageMerchants(MerchantQueryDTO query) {
        String tenantId = TenantContext.getTenantId();
        Page<Merchant> page = new Page<>(query.getPage(), query.getSize());

        LambdaQueryWrapper<Merchant> wrapper = new LambdaQueryWrapper<Merchant>()
                .eq(Merchant::getTenantId, tenantId)
                .eq(Merchant::getIsDeleted, 0);

        if (StringUtils.hasText(query.getKeyword())) {
            wrapper.and(w -> w.like(Merchant::getName, query.getKeyword())
                    .or().like(Merchant::getBrandName, query.getKeyword())
                    .or().like(Merchant::getMerchantCode, query.getKeyword()));
        }

        if (StringUtils.hasText(query.getStatus())) {
            wrapper.eq(Merchant::getStatus, query.getStatus());
        }

        if (StringUtils.hasText(query.getIndustryCategory())) {
            wrapper.eq(Merchant::getIndustryCategory, query.getIndustryCategory());
        }

        if (StringUtils.hasText(query.getCity())) {
            wrapper.eq(Merchant::getCity, query.getCity());
        }

        if (query.getMinCompleteness() != null && query.getMinCompleteness() > 0) {
            wrapper.ge(Merchant::getCompletenessScore, query.getMinCompleteness());
        }

        wrapper.orderByDesc(Merchant::getCreatedAt);

        Page<Merchant> merchantPage = merchantMapper.selectPage(page, wrapper);

        Page<MerchantDetailVO> voPage = new Page<>(merchantPage.getCurrent(), merchantPage.getSize(), merchantPage.getTotal());
        List<MerchantDetailVO> records = merchantPage.getRecords().stream()
                .map(this::toDetailVO)
                .toList();
        voPage.setRecords(records);
        return voPage;
    }

    @Override
    public MerchantCompletenessVO getCompleteness(Long id) {
        Merchant merchant = getMerchantEntity(id);
        var calc = ProfileCompletenessCalculator.calculate(merchant);

        String advice = switch (calc.statusLevel()) {
            case "EXCELLENT" -> "商家资料完整度极高，已达到AI高精度内容生成标准。";
            case "GOOD" -> "商家主要信息已就绪，建议补齐缺失项以获得更专业的AI获客脚本。";
            default -> "资料缺失较多，当前可能影响AI对产品卖点及门店位置的正确识别，建议尽快补全。";
        };

        return new MerchantCompletenessVO(id, calc.score(), calc.statusLevel(), calc.missingItems(), advice);
    }

    @Override
    public List<MerchantAuditLog> listAuditLogs(Long id) {
        String tenantId = TenantContext.getTenantId();
        return auditLogMapper.selectList(new LambdaQueryWrapper<MerchantAuditLog>()
                .eq(MerchantAuditLog::getTenantId, tenantId)
                .eq(MerchantAuditLog::getMerchantId, id)
                .orderByDesc(MerchantAuditLog::getCreatedAt)
                .last("LIMIT 50"));
    }

    private Merchant getMerchantEntity(Long id) {
        String tenantId = TenantContext.getTenantId();
        Merchant merchant = merchantMapper.selectOne(new LambdaQueryWrapper<Merchant>()
                .eq(Merchant::getId, id)
                .eq(Merchant::getTenantId, tenantId)
                .eq(Merchant::getIsDeleted, 0));
        if (merchant == null) {
            throw new BusinessException(404, "商家不存在或已被归档");
        }
        return merchant;
    }

    private void recordAuditLog(Long merchantId, String action, String fieldName, String oldValue, String newValue) {
        try {
            MerchantAuditLog log = new MerchantAuditLog();
            log.setTenantId(TenantContext.getTenantId());
            log.setMerchantId(merchantId);
            log.setAction(action);
            log.setFieldName(fieldName);
            log.setOldValue(oldValue);
            log.setNewValue(newValue);
            log.setOperatorId(TenantContext.getUserId() != null ? TenantContext.getUserId() : "sys_admin");
            log.setOperatorName(TenantContext.getUsername() != null ? TenantContext.getUsername() : "系统操作员");
            log.setCreatedAt(OffsetDateTime.now());
            auditLogMapper.insert(log);
        } catch (Exception e) {
            log.warn("记录商家审计日志失败: {}", e.getMessage());
        }
    }

    private MerchantDetailVO toDetailVO(Merchant m) {
        MerchantDetailVO vo = new MerchantDetailVO();
        vo.setId(m.getId());
        vo.setTenantId(m.getTenantId());
        vo.setMerchantCode(m.getMerchantCode());
        vo.setName(m.getName());
        vo.setDisplayName(m.getDisplayName());
        vo.setBrandName(m.getBrandName());
        vo.setIndustryCategory(m.getIndustryCategory());
        vo.setIndustrySubCategory(m.getIndustrySubCategory());
        vo.setCountryCode(m.getCountryCode());
        vo.setCity(m.getCity());
        vo.setAddress(m.getAddress());
        vo.setDefaultTimezone(m.getDefaultTimezone());
        vo.setDefaultCurrency(m.getDefaultCurrency());
        vo.setDefaultLocale(m.getDefaultLocale());
        vo.setContactName(m.getContactName());
        vo.setContactPhone(m.getContactPhone());
        vo.setContactEmail(m.getContactEmail());
        vo.setDescription(m.getDescription());
        vo.setLogoUrl(m.getLogoUrl());
        vo.setBusinessLicenseNo(m.getBusinessLicenseNo());
        vo.setStatus(m.getStatus());
        vo.setCompletenessScore(m.getCompletenessScore());

        List<String> missing = fromJson(m.getMissingItems());
        vo.setMissingItems(missing);

        int score = m.getCompletenessScore() != null ? m.getCompletenessScore() : 0;
        if (score >= 85) {
            vo.setCompletenessLevel("EXCELLENT");
        } else if (score >= 60) {
            vo.setCompletenessLevel("GOOD");
        } else {
            vo.setCompletenessLevel("POOR");
        }

        vo.setCreatedAt(m.getCreatedAt());
        vo.setUpdatedAt(m.getUpdatedAt());
        return vo;
    }

    private String toJson(Object obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            return "[]";
        }
    }

    private List<String> fromJson(String json) {
        if (!StringUtils.hasText(json)) {
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
