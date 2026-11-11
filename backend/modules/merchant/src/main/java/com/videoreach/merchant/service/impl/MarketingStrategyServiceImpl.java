package com.videoreach.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.videoreach.common.core.exception.BusinessException;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.merchant.domain.AudienceProfile;
import com.videoreach.merchant.domain.Brand;
import com.videoreach.merchant.domain.Campaign;
import com.videoreach.merchant.domain.Store;
import com.videoreach.merchant.dto.AudienceProfileVO;
import com.videoreach.merchant.dto.CampaignVO;
import com.videoreach.merchant.dto.CreateAudienceProfileDTO;
import com.videoreach.merchant.dto.CreateCampaignDTO;
import com.videoreach.merchant.repository.AudienceProfileMapper;
import com.videoreach.merchant.repository.BrandMapper;
import com.videoreach.merchant.repository.CampaignMapper;
import com.videoreach.merchant.repository.StoreMapper;
import com.videoreach.merchant.service.MarketingStrategyService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class MarketingStrategyServiceImpl implements MarketingStrategyService {

    private final AudienceProfileMapper audienceProfileMapper;
    private final CampaignMapper campaignMapper;
    private final BrandMapper brandMapper;
    private final StoreMapper storeMapper;
    private final ObjectMapper objectMapper;

    public MarketingStrategyServiceImpl(
            AudienceProfileMapper audienceProfileMapper,
            CampaignMapper campaignMapper,
            BrandMapper brandMapper,
            StoreMapper storeMapper,
            ObjectMapper objectMapper) {
        this.audienceProfileMapper = audienceProfileMapper;
        this.campaignMapper = campaignMapper;
        this.brandMapper = brandMapper;
        this.storeMapper = storeMapper;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<AudienceProfileVO> listAudienceProfiles(Long merchantId, Long brandId) {
        String tenantId = TenantContext.getTenantId();
        LambdaQueryWrapper<AudienceProfile> query = new LambdaQueryWrapper<AudienceProfile>()
                .eq(AudienceProfile::getTenantId, tenantId)
                .eq(merchantId != null, AudienceProfile::getMerchantId, merchantId)
                .eq(brandId != null, AudienceProfile::getBrandId, brandId)
                .orderByDesc(AudienceProfile::getId);

        List<AudienceProfile> list = audienceProfileMapper.selectList(query);
        if (list.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Long, String> brandNames = getBrandNameMap(tenantId, merchantId);
        List<AudienceProfileVO> result = new ArrayList<>();
        for (AudienceProfile ap : list) {
            result.add(toAudienceVO(ap, brandNames.get(ap.getBrandId())));
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AudienceProfileVO createAudienceProfile(CreateAudienceProfileDTO dto) {
        String tenantId = TenantContext.getTenantId();

        AudienceProfile ap = new AudienceProfile();
        ap.setTenantId(tenantId);
        ap.setMerchantId(dto.getMerchantId());
        ap.setBrandId(dto.getBrandId());
        ap.setName(dto.getName());
        ap.setDemographics(dto.getDemographics());
        ap.setPainPoints(toJson(dto.getPainPoints()));
        ap.setBuyingMotivation(toJson(dto.getBuyingMotivation()));
        ap.setHesitations(toJson(dto.getHesitations()));
        ap.setSuggestedCta(dto.getSuggestedCta());
        ap.setStatus("ACTIVE");
        ap.setCreatedAt(OffsetDateTime.now());
        ap.setUpdatedAt(OffsetDateTime.now());

        audienceProfileMapper.insert(ap);
        String brandName = getBrandName(tenantId, ap.getBrandId());
        return toAudienceVO(ap, brandName);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AudienceProfileVO updateAudienceProfile(Long id, CreateAudienceProfileDTO dto) {
        String tenantId = TenantContext.getTenantId();
        AudienceProfile ap = audienceProfileMapper.selectOne(
                new LambdaQueryWrapper<AudienceProfile>()
                        .eq(AudienceProfile::getTenantId, tenantId)
                        .eq(AudienceProfile::getId, id));
        if (ap == null) {
            throw new BusinessException(404, "客群画像不存在");
        }

        if (dto.getBrandId() != null) ap.setBrandId(dto.getBrandId());
        if (StringUtils.hasText(dto.getName())) ap.setName(dto.getName());
        if (StringUtils.hasText(dto.getDemographics())) ap.setDemographics(dto.getDemographics());
        if (dto.getPainPoints() != null) ap.setPainPoints(toJson(dto.getPainPoints()));
        if (dto.getBuyingMotivation() != null) ap.setBuyingMotivation(toJson(dto.getBuyingMotivation()));
        if (dto.getHesitations() != null) ap.setHesitations(toJson(dto.getHesitations()));
        if (StringUtils.hasText(dto.getSuggestedCta())) ap.setSuggestedCta(dto.getSuggestedCta());
        ap.setUpdatedAt(OffsetDateTime.now());

        audienceProfileMapper.updateById(ap);
        String brandName = getBrandName(tenantId, ap.getBrandId());
        return toAudienceVO(ap, brandName);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteAudienceProfile(Long id) {
        String tenantId = TenantContext.getTenantId();
        audienceProfileMapper.delete(
                new LambdaQueryWrapper<AudienceProfile>()
                        .eq(AudienceProfile::getTenantId, tenantId)
                        .eq(AudienceProfile::getId, id));
    }

    @Override
    public List<CampaignVO> listCampaigns(Long merchantId, Long brandId, Long storeId, Boolean onlyActive) {
        String tenantId = TenantContext.getTenantId();
        OffsetDateTime now = OffsetDateTime.now();

        LambdaQueryWrapper<Campaign> query = new LambdaQueryWrapper<Campaign>()
                .eq(Campaign::getTenantId, tenantId)
                .eq(merchantId != null, Campaign::getMerchantId, merchantId)
                .eq(brandId != null, Campaign::getBrandId, brandId)
                .eq(storeId != null, Campaign::getStoreId, storeId);

        // 活动时效守卫 (Validity Guard): 严格仅返回进行中且在生效时间窗口内的活动
        if (Boolean.TRUE.equals(onlyActive)) {
            query.eq(Campaign::getStatus, "ACTIVE")
                 .le(Campaign::getStartAt, now)
                 .ge(Campaign::getEndAt, now);
        }

        query.orderByDesc(Campaign::getId);

        List<Campaign> campaigns = campaignMapper.selectList(query);
        if (campaigns.isEmpty()) {
            return new ArrayList<>();
        }

        Map<Long, String> brandNames = getBrandNameMap(tenantId, merchantId);
        Map<Long, String> storeNames = getStoreNameMap(tenantId, merchantId);

        List<CampaignVO> result = new ArrayList<>();
        for (Campaign c : campaigns) {
            CampaignVO vo = toCampaignVO(c, brandNames.get(c.getBrandId()), storeNames.get(c.getStoreId()), now);
            result.add(vo);
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CampaignVO createCampaign(CreateCampaignDTO dto) {
        String tenantId = TenantContext.getTenantId();
        String datePrefix = OffsetDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMM"));
        String code = "CMP-" + datePrefix + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();

        Campaign c = new Campaign();
        c.setTenantId(tenantId);
        c.setMerchantId(dto.getMerchantId());
        c.setBrandId(dto.getBrandId());
        c.setStoreId(dto.getStoreId());
        c.setCampaignCode(code);
        c.setTitle(dto.getTitle());
        c.setCampaignType(StringUtils.hasText(dto.getCampaignType()) ? dto.getCampaignType() : "DISCOUNT");
        c.setOfferDetails(dto.getOfferDetails());
        c.setBannerUrl(dto.getBannerUrl());
        c.setStartAt(dto.getStartAt() != null ? dto.getStartAt() : OffsetDateTime.now());
        c.setEndAt(dto.getEndAt() != null ? dto.getEndAt() : OffsetDateTime.now().plusDays(30));
        c.setQuotaLimit(dto.getQuotaLimit() != null ? dto.getQuotaLimit() : 100);
        c.setQuotaRemaining(dto.getQuotaLimit() != null ? dto.getQuotaLimit() : 100);
        c.setStatus("ACTIVE");
        c.setCreatedAt(OffsetDateTime.now());
        c.setUpdatedAt(OffsetDateTime.now());

        campaignMapper.insert(c);

        String brandName = getBrandName(tenantId, c.getBrandId());
        String storeName = getStoreName(tenantId, c.getStoreId());
        return toCampaignVO(c, brandName, storeName, OffsetDateTime.now());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCampaignStatus(Long id, String status) {
        String tenantId = TenantContext.getTenantId();
        Campaign c = campaignMapper.selectOne(
                new LambdaQueryWrapper<Campaign>()
                        .eq(Campaign::getTenantId, tenantId)
                        .eq(Campaign::getId, id));
        if (c == null) {
            throw new BusinessException(404, "营销活动不存在");
        }
        c.setStatus(status);
        c.setUpdatedAt(OffsetDateTime.now());
        campaignMapper.updateById(c);
    }

    private AudienceProfileVO toAudienceVO(AudienceProfile ap, String brandName) {
        AudienceProfileVO vo = new AudienceProfileVO();
        vo.setId(ap.getId());
        vo.setTenantId(ap.getTenantId());
        vo.setMerchantId(ap.getMerchantId());
        vo.setBrandId(ap.getBrandId());
        vo.setBrandName(brandName);
        vo.setName(ap.getName());
        vo.setDemographics(ap.getDemographics());
        vo.setPainPoints(fromJsonList(ap.getPainPoints()));
        vo.setBuyingMotivation(fromJsonList(ap.getBuyingMotivation()));
        vo.setHesitations(fromJsonList(ap.getHesitations()));
        vo.setSuggestedCta(ap.getSuggestedCta());
        vo.setStatus(ap.getStatus());
        vo.setCreatedAt(ap.getCreatedAt());
        vo.setUpdatedAt(ap.getUpdatedAt());
        return vo;
    }

    private CampaignVO toCampaignVO(Campaign c, String brandName, String storeName, OffsetDateTime now) {
        CampaignVO vo = new CampaignVO();
        vo.setId(c.getId());
        vo.setTenantId(c.getTenantId());
        vo.setMerchantId(c.getMerchantId());
        vo.setBrandId(c.getBrandId());
        vo.setBrandName(brandName);
        vo.setStoreId(c.getStoreId());
        vo.setStoreName(storeName);
        vo.setCampaignCode(c.getCampaignCode());
        vo.setTitle(c.getTitle());
        vo.setCampaignType(c.getCampaignType());
        vo.setOfferDetails(c.getOfferDetails());
        vo.setBannerUrl(c.getBannerUrl());
        vo.setStartAt(c.getStartAt());
        vo.setEndAt(c.getEndAt());
        vo.setQuotaLimit(c.getQuotaLimit());
        vo.setQuotaRemaining(c.getQuotaRemaining());
        vo.setStatus(c.getStatus());

        boolean valid = "ACTIVE".equals(c.getStatus())
                && (c.getStartAt() == null || !now.isBefore(c.getStartAt()))
                && (c.getEndAt() == null || !now.isAfter(c.getEndAt()));
        vo.setIsCurrentlyValid(valid);

        vo.setCreatedAt(c.getCreatedAt());
        vo.setUpdatedAt(c.getUpdatedAt());
        return vo;
    }

    private Map<Long, String> getBrandNameMap(String tenantId, Long merchantId) {
        LambdaQueryWrapper<Brand> qw = new LambdaQueryWrapper<Brand>()
                .eq(Brand::getTenantId, tenantId)
                .eq(merchantId != null, Brand::getMerchantId, merchantId);
        List<Brand> brands = brandMapper.selectList(qw);
        return brands.stream().collect(Collectors.toMap(Brand::getId, Brand::getName, (k1, k2) -> k1));
    }

    private String getBrandName(String tenantId, Long brandId) {
        if (brandId == null) return null;
        Brand b = brandMapper.selectOne(
                new LambdaQueryWrapper<Brand>()
                        .eq(Brand::getTenantId, tenantId)
                        .eq(Brand::getId, brandId));
        return b != null ? b.getName() : null;
    }

    private Map<Long, String> getStoreNameMap(String tenantId, Long merchantId) {
        LambdaQueryWrapper<Store> qw = new LambdaQueryWrapper<Store>()
                .eq(Store::getTenantId, tenantId)
                .eq(merchantId != null, Store::getMerchantId, merchantId);
        List<Store> stores = storeMapper.selectList(qw);
        return stores.stream().collect(Collectors.toMap(Store::getId, Store::getStoreName, (k1, k2) -> k1));
    }

    private String getStoreName(String tenantId, Long storeId) {
        if (storeId == null) return "全门店通用";
        Store s = storeMapper.selectOne(
                new LambdaQueryWrapper<Store>()
                        .eq(Store::getTenantId, tenantId)
                        .eq(Store::getId, storeId));
        return s != null ? s.getStoreName() : "全门店通用";
    }

    private String toJson(Object obj) {
        if (obj == null) return null;
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (Exception e) {
            return "[]";
        }
    }

    private List<String> fromJsonList(String json) {
        if (!StringUtils.hasText(json)) return new ArrayList<>();
        try {
            return objectMapper.readValue(json, new TypeReference<List<String>>() {});
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
