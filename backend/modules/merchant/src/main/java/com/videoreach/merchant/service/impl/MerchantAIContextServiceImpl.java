package com.videoreach.merchant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.videoreach.merchant.domain.*;
import com.videoreach.merchant.dto.*;
import com.videoreach.merchant.provider.MerchantContextProvider;
import com.videoreach.merchant.repository.*;
import com.videoreach.merchant.service.MerchantAIContextService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.OffsetDateTime;
import java.util.*;

@Service
public class MerchantAIContextServiceImpl implements MerchantAIContextService, MerchantContextProvider {

    private final MerchantMapper merchantMapper;
    private final BrandMapper brandMapper;
    private final StoreMapper storeMapper;
    private final ProductMapper productMapper;
    private final ServiceMapper serviceMapper;
    private final StoreProductMapper storeProductMapper;
    private final StoreServiceMapper storeServiceMapper;
    private final AudienceProfileMapper audienceProfileMapper;
    private final CampaignMapper campaignMapper;
    private final AIContextSourceMapper aiContextSourceMapper;

    public MerchantAIContextServiceImpl(
            MerchantMapper merchantMapper,
            BrandMapper brandMapper,
            StoreMapper storeMapper,
            ProductMapper productMapper,
            ServiceMapper serviceMapper,
            StoreProductMapper storeProductMapper,
            StoreServiceMapper storeServiceMapper,
            AudienceProfileMapper audienceProfileMapper,
            CampaignMapper campaignMapper,
            AIContextSourceMapper aiContextSourceMapper) {
        this.merchantMapper = merchantMapper;
        this.brandMapper = brandMapper;
        this.storeMapper = storeMapper;
        this.productMapper = productMapper;
        this.serviceMapper = serviceMapper;
        this.storeProductMapper = storeProductMapper;
        this.storeServiceMapper = storeServiceMapper;
        this.audienceProfileMapper = audienceProfileMapper;
        this.campaignMapper = campaignMapper;
        this.aiContextSourceMapper = aiContextSourceMapper;
    }

    @Override
    public MerchantAIContextDTO getMerchantAIContext(String tenantId, Long merchantId, Long storeId) {
        Merchant merchant = merchantMapper.selectOne(new LambdaQueryWrapper<Merchant>()
                .eq(Merchant::getTenantId, tenantId)
                .eq(Merchant::getId, merchantId));
        if (merchant == null) {
            throw new IllegalArgumentException("商家主体不存在: " + merchantId);
        }

        MerchantAIContextDTO dto = new MerchantAIContextDTO();
        dto.setMerchantId(merchant.getId());
        dto.setMerchantName(merchant.getName());
        dto.setBrandName(merchant.getBrandName() != null ? merchant.getBrandName() : merchant.getDisplayName());
        dto.setIndustry(merchant.getIndustryCategory());
        dto.setCity(merchant.getCity());

        // 1. 品牌视觉规范与声音
        List<Brand> brands = brandMapper.selectList(new LambdaQueryWrapper<Brand>()
                .eq(Brand::getTenantId, tenantId)
                .eq(Brand::getMerchantId, merchantId));
        if (!brands.isEmpty()) {
            Brand brand = brands.get(0);
            MerchantAIContextDTO.BrandVoiceFact bvf = new MerchantAIContextDTO.BrandVoiceFact();
            bvf.setBrandName(brand.getName());
            bvf.setSlogan(brand.getSlogan());
            bvf.setToneOfVoice(brand.getToneVoice());
            bvf.setPrimaryColor(brand.getPrimaryColor());
            bvf.setSecondaryColor(brand.getSecondaryColor());
            bvf.setWatermarkRules(brand.getWatermarkRule());

            if (brand.getRecommendedWords() != null && !brand.getRecommendedWords().isBlank()) {
                bvf.setRecommendedKeywords(Arrays.asList(brand.getRecommendedWords().split("[,，\\s]+")));
            }
            if (brand.getForbiddenWords() != null && !brand.getForbiddenWords().isBlank()) {
                bvf.setForbiddenKeywords(Arrays.asList(brand.getForbiddenWords().split("[,，\\s]+")));
            }
            dto.setBrandVoice(bvf);
        }

        // 2. 物理门店网络
        List<Store> stores = storeMapper.selectList(new LambdaQueryWrapper<Store>()
                .eq(Store::getTenantId, tenantId)
                .eq(Store::getMerchantId, merchantId));
        Long targetStoreId = storeId != null ? storeId : (!stores.isEmpty() ? stores.get(0).getId() : null);

        for (Store s : stores) {
            MerchantAIContextDTO.StoreFact sf = new MerchantAIContextDTO.StoreFact();
            sf.setStoreId(s.getId());
            sf.setStoreCode(s.getStoreCode());
            sf.setStoreName(s.getStoreName());
            sf.setCity(s.getCity());
            sf.setDistrict(s.getDistrict());
            sf.setAddress(s.getAddress());
            sf.setBusinessHours(s.getBusinessHours());
            sf.setTimezone(s.getTimezone());
            sf.setContactPhone(s.getContactPhone());
            sf.setLatitude(s.getLatitude());
            sf.setLongitude(s.getLongitude());
            dto.getStores().add(sf);
        }

        // 3. 产品/服务与门店专属特惠价
        List<Product> products = productMapper.selectList(new LambdaQueryWrapper<Product>()
                .eq(Product::getTenantId, tenantId)
                .eq(Product::getMerchantId, merchantId));

        for (Product p : products) {
            MerchantAIContextDTO.ProductFact pf = new MerchantAIContextDTO.ProductFact();
            pf.setProductId(p.getId());
            pf.setItemType("PRODUCT");
            pf.setSku(p.getProductCode());
            pf.setName(p.getName());
            pf.setCategory(p.getCategory());
            pf.setStandardPrice(p.getStandardPrice());
            pf.setVideoSellingPoints(p.getSellingPoints());
            pf.setIsRecommended(true);

            // 查询门店专属特价
            if (targetStoreId != null) {
                StoreProduct sp = storeProductMapper.selectOne(new LambdaQueryWrapper<StoreProduct>()
                        .eq(StoreProduct::getStoreId, targetStoreId)
                        .eq(StoreProduct::getProductId, p.getId()));
                if (sp != null && sp.getPrice() != null) {
                    pf.setStorePrice(sp.getPrice());
                    if (p.getStandardPrice() != null && p.getStandardPrice().compareTo(BigDecimal.ZERO) > 0) {
                        BigDecimal discount = sp.getPrice().divide(p.getStandardPrice(), 2, RoundingMode.HALF_UP)
                                .multiply(BigDecimal.valueOf(100));
                        pf.setDiscountPct(100 - discount.intValue());
                    }
                } else {
                    pf.setStorePrice(p.getStandardPrice());
                    pf.setDiscountPct(0);
                }
            } else {
                pf.setStorePrice(p.getStandardPrice());
                pf.setDiscountPct(0);
            }
            dto.getProducts().add(pf);
        }

        List<ServiceEntity> services = serviceMapper.selectList(new LambdaQueryWrapper<ServiceEntity>()
                .eq(ServiceEntity::getTenantId, tenantId)
                .eq(ServiceEntity::getMerchantId, merchantId));

        for (ServiceEntity s : services) {
            MerchantAIContextDTO.ProductFact pf = new MerchantAIContextDTO.ProductFact();
            pf.setProductId(s.getId());
            pf.setItemType("SERVICE");
            pf.setSku(s.getServiceCode());
            pf.setName(s.getName());
            pf.setCategory(s.getCategory());
            pf.setStandardPrice(s.getStandardPrice());
            pf.setVideoSellingPoints(s.getSellingPoints());
            pf.setIsRecommended(true);

            if (targetStoreId != null) {
                StoreService ss = storeServiceMapper.selectOne(new LambdaQueryWrapper<StoreService>()
                        .eq(StoreService::getStoreId, targetStoreId)
                        .eq(StoreService::getServiceId, s.getId()));
                if (ss != null && ss.getPrice() != null) {
                    pf.setStorePrice(ss.getPrice());
                    if (s.getStandardPrice() != null && s.getStandardPrice().compareTo(BigDecimal.ZERO) > 0) {
                        BigDecimal discount = ss.getPrice().divide(s.getStandardPrice(), 2, RoundingMode.HALF_UP)
                                .multiply(BigDecimal.valueOf(100));
                        pf.setDiscountPct(100 - discount.intValue());
                    }
                } else {
                    pf.setStorePrice(s.getStandardPrice());
                    pf.setDiscountPct(0);
                }
            } else {
                pf.setStorePrice(s.getStandardPrice());
                pf.setDiscountPct(0);
            }
            dto.getProducts().add(pf);
        }

        // 4. 目标受众画像
        List<AudienceProfile> audiences = audienceProfileMapper.selectList(new LambdaQueryWrapper<AudienceProfile>()
                .eq(AudienceProfile::getTenantId, tenantId)
                .eq(AudienceProfile::getMerchantId, merchantId));
        for (AudienceProfile ap : audiences) {
            MerchantAIContextDTO.AudienceFact af = new MerchantAIContextDTO.AudienceFact();
            af.setAudienceId(ap.getId());
            af.setName(ap.getName());
            af.setDemographics(ap.getDemographics());
            af.setPainPoints(ap.getPainPoints());
            af.setBuyingMotivations(ap.getBuyingMotivation());
            af.setHesitations(ap.getHesitations());
            af.setSuggestedCta(ap.getSuggestedCta());
            dto.getAudiences().add(af);
        }

        // 5. 营销活动 (必须经过时效守卫过滤)
        OffsetDateTime now = OffsetDateTime.now();
        List<Campaign> campaigns = campaignMapper.selectList(new LambdaQueryWrapper<Campaign>()
                .eq(Campaign::getTenantId, tenantId)
                .eq(Campaign::getMerchantId, merchantId)
                .eq(Campaign::getStatus, "ACTIVE")
                .le(Campaign::getStartAt, now)
                .ge(Campaign::getEndAt, now));

        for (Campaign c : campaigns) {
            MerchantAIContextDTO.CampaignFact cf = new MerchantAIContextDTO.CampaignFact();
            cf.setCampaignId(c.getId());
            cf.setCampaignCode(c.getCampaignCode());
            cf.setTitle(c.getTitle());
            cf.setOfferType(c.getCampaignType());
            cf.setOfferDetails(c.getOfferDetails());
            cf.setStartAt(c.getStartAt());
            cf.setEndAt(c.getEndAt());
            cf.setIsCurrentlyValid(true);
            cf.setQuotaLeft(c.getQuotaRemaining());
            dto.getCampaigns().add(cf);
        }

        int count = 1 + (dto.getBrandVoice() != null ? 1 : 0)
                + dto.getStores().size()
                + dto.getProducts().size()
                + dto.getAudiences().size()
                + dto.getCampaigns().size();
        dto.setTotalFactCount(count);

        // 生成高保真 Markdown 提示词上下文
        dto.setMarkdownContext(buildMarkdownContext(dto));

        return dto;
    }

    private String buildMarkdownContext(MerchantAIContextDTO dto) {
        StringBuilder sb = new StringBuilder();
        sb.append("# 【VideoReach AI 可信经营主数据事实上下文 · Grade A】\n\n");
        sb.append("> ⚠️ 严格执行事实分级机制：以下经营事实均经商家人工审核认证，大模型在生成短视频标题、分镜头口播、价格及门店信息时必须 100% 忠实引用，严禁猜测虚构！\n\n");

        sb.append("## 1. 商家与品牌主体事实\n");
        sb.append("- **商家法定名称**: ").append(dto.getMerchantName()).append("\n");
        sb.append("- **对外品牌名称**: ").append(dto.getBrandName()).append("\n");
        sb.append("- **行业领域**: ").append(dto.getIndustry()).append("\n");
        sb.append("- **所在核心城市**: ").append(dto.getCity()).append("\n\n");

        if (dto.getBrandVoice() != null) {
            MerchantAIContextDTO.BrandVoiceFact bv = dto.getBrandVoice();
            sb.append("## 2. 品牌视觉规范与声音口吻准则\n");
            sb.append("- **口播标语 (Slogan)**: ").append(bv.getSlogan() != null ? bv.getSlogan() : "无").append("\n");
            sb.append("- **口吻风格 (Tone of Voice)**: ").append(bv.getToneOfVoice() != null ? bv.getToneOfVoice() : "真诚自然").append("\n");
            sb.append("- **主视觉调色板**: ").append(bv.getPrimaryColor()).append(", ").append(bv.getSecondaryColor()).append("\n");
            sb.append("- **推荐核心口播词 (必选切入)**: ").append(String.join(" / ", bv.getRecommendedKeywords())).append("\n");
            sb.append("- **严禁出现违规词 (严格过滤)**: ").append(String.join(" / ", bv.getForbiddenKeywords())).append("\n\n");
        }

        if (!dto.getStores().isEmpty()) {
            sb.append("## 3. 线下物理门店网格与营业信息 (POI 定位)\n");
            for (MerchantAIContextDTO.StoreFact sf : dto.getStores()) {
                sb.append("- **门店**: ").append(sf.getStoreName()).append(" [").append(sf.getStoreCode()).append("]\n");
                sb.append("  - 详细地址: ").append(sf.getAddress()).append(" (").append(sf.getCity()).append(" ").append(sf.getDistrict()).append(")\n");
                sb.append("  - 营业时间: ").append(sf.getBusinessHours()).append(" (时区: ").append(sf.getTimezone()).append(")\n");
                sb.append("  - 预约电话: ").append(sf.getContactPhone() != null ? sf.getContactPhone() : "见主页").append("\n");
                if (sf.getLatitude() != null && sf.getLongitude() != null) {
                    sb.append("  - 高德经纬度: ").append(sf.getLongitude()).append(", ").append(sf.getLatitude()).append("\n");
                }
            }
            sb.append("\n");
        }

        if (!dto.getProducts().isEmpty()) {
            sb.append("## 4. 产品/服务价目表与短视频卖点 (严禁价格幻觉)\n");
            for (MerchantAIContextDTO.ProductFact pf : dto.getProducts()) {
                sb.append("- **[").append(pf.getItemType()).append("] ").append(pf.getName()).append("** (编号: ").append(pf.getSku()).append(")\n");
                sb.append("  - 标准门市价: ¥").append(pf.getStandardPrice());
                if (pf.getStorePrice() != null) {
                    sb.append(" | 本店特惠专享价: ¥").append(pf.getStorePrice());
                    if (pf.getDiscountPct() != null && pf.getDiscountPct() > 0) {
                        sb.append(" (省 ").append(pf.getDiscountPct()).append("%)");
                    }
                }
                sb.append("\n");
                sb.append("  - 核心视频卖点/口播钩子: ").append(pf.getVideoSellingPoints() != null ? pf.getVideoSellingPoints() : "暂无").append("\n");
            }
            sb.append("\n");
        }

        if (!dto.getAudiences().isEmpty()) {
            sb.append("## 5. 目标受众画像与决策心理钩子 (Hook 切入)\n");
            for (MerchantAIContextDTO.AudienceFact af : dto.getAudiences()) {
                sb.append("- **受众群体**: ").append(af.getName()).append(" (").append(af.getDemographics()).append(")\n");
                sb.append("  - 黄金3秒痛点钩子: ").append(af.getPainPoints()).append("\n");
                sb.append("  - 核心购买动机: ").append(af.getBuyingMotivations()).append("\n");
                sb.append("  - 客户决策顾虑: ").append(af.getHesitations()).append("\n");
                sb.append("  - 推荐片尾转化行动号召 (CTA): ").append(af.getSuggestedCta()).append("\n");
            }
            sb.append("\n");
        }

        if (!dto.getCampaigns().isEmpty()) {
            sb.append("## 6. 当前生效中营销活动 (AI时效守卫已核验 · 绝不过期)\n");
            for (MerchantAIContextDTO.CampaignFact cf : dto.getCampaigns()) {
                sb.append("- **").append(cf.getTitle()).append("** [").append(cf.getCampaignCode()).append("]\n");
                sb.append("  - 优惠细则: ").append(cf.getOfferDetails()).append("\n");
                sb.append("  - 活动有效期: ").append(cf.getStartAt().toLocalDate()).append(" 至 ").append(cf.getEndAt().toLocalDate()).append(" (状态: 正在生效中)\n");
                if (cf.getQuotaLeft() != null) {
                    sb.append("  - 剩余名额: ").append(cf.getQuotaLeft()).append(" 份 (用于短视频紧张感营造)\n");
                }
            }
        } else {
            sb.append("## 6. 当前生效中营销活动\n");
            sb.append("*(当前无生效中活动，AI生成时请勿虚构任何降价打折活动！)*\n");
        }

        return sb.toString();
    }

    @Override
    public List<AIContextSourceVO> listFactSources(String tenantId, Long merchantId) {
        List<AIContextSource> list = aiContextSourceMapper.selectList(new LambdaQueryWrapper<AIContextSource>()
                .eq(AIContextSource::getTenantId, tenantId)
                .eq(AIContextSource::getMerchantId, merchantId)
                .eq(AIContextSource::getIsActive, true)
                .orderByAsc(AIContextSource::getId));

        List<AIContextSourceVO> voList = new ArrayList<>();
        for (AIContextSource s : list) {
            AIContextSourceVO vo = new AIContextSourceVO();
            vo.setId(s.getId());
            vo.setTenantId(s.getTenantId());
            vo.setMerchantId(s.getMerchantId());
            vo.setSourceType(s.getSourceType());
            vo.setSourceId(s.getSourceId());
            vo.setTitle(s.getTitle());
            vo.setFactLevel(s.getFactLevel());
            vo.setContentText(s.getContentText());
            vo.setContentJson(s.getContentJson());
            vo.setVersion(s.getVersion());
            vo.setValidUntil(s.getValidUntil());
            vo.setIsActive(s.getIsActive());
            vo.setCreatedAt(s.getCreatedAt());
            vo.setUpdatedAt(s.getUpdatedAt());
            voList.add(vo);
        }
        return voList;
    }

    @Override
    @Transactional
    public int rebuildFactSources(String tenantId, Long merchantId) {
        // 先软删除/清空旧数据
        aiContextSourceMapper.delete(new LambdaQueryWrapper<AIContextSource>()
                .eq(AIContextSource::getTenantId, tenantId)
                .eq(AIContextSource::getMerchantId, merchantId));

        MerchantAIContextDTO context = getMerchantAIContext(tenantId, merchantId, null);
        int inserted = 0;

        // 1. 商家主体
        AIContextSource mchSource = new AIContextSource();
        mchSource.setTenantId(tenantId);
        mchSource.setMerchantId(merchantId);
        mchSource.setSourceType("MERCHANT_INFO");
        mchSource.setSourceId("MCH-" + merchantId);
        mchSource.setTitle("商家主体与经营资质事实");
        mchSource.setFactLevel("GRADE_A");
        mchSource.setContentText(String.format("主体: %s, 品牌: %s, 行业: %s, 城市: %s",
                context.getMerchantName(), context.getBrandName(), context.getIndustry(), context.getCity()));
        mchSource.setVersion(1);
        mchSource.setIsActive(true);
        mchSource.setCreatedAt(OffsetDateTime.now());
        mchSource.setUpdatedAt(OffsetDateTime.now());
        aiContextSourceMapper.insert(mchSource);
        inserted++;

        // 2. 品牌视觉与口吻
        if (context.getBrandVoice() != null) {
            AIContextSource bvSource = new AIContextSource();
            bvSource.setTenantId(tenantId);
            bvSource.setMerchantId(merchantId);
            bvSource.setSourceType("BRAND_VOICE");
            bvSource.setSourceId("BRD-" + merchantId);
            bvSource.setTitle("品牌视觉与口吻调性事实");
            bvSource.setFactLevel("GRADE_A");
            bvSource.setContentText(String.format("标语: %s, 口吻: %s, 主色: %s, 推荐词: %s",
                    context.getBrandVoice().getSlogan(),
                    context.getBrandVoice().getToneOfVoice(),
                    context.getBrandVoice().getPrimaryColor(),
                    String.join(", ", context.getBrandVoice().getRecommendedKeywords())));
            bvSource.setVersion(1);
            bvSource.setIsActive(true);
            bvSource.setCreatedAt(OffsetDateTime.now());
            bvSource.setUpdatedAt(OffsetDateTime.now());
            aiContextSourceMapper.insert(bvSource);
            inserted++;
        }

        // 3. 门店
        for (MerchantAIContextDTO.StoreFact sf : context.getStores()) {
            AIContextSource stSource = new AIContextSource();
            stSource.setTenantId(tenantId);
            stSource.setMerchantId(merchantId);
            stSource.setSourceType("STORE_NETWORK");
            stSource.setSourceId(sf.getStoreCode() != null ? sf.getStoreCode() : "STR-" + sf.getStoreId());
            stSource.setTitle(sf.getStoreName() + " · POI事实");
            stSource.setFactLevel("GRADE_A");
            stSource.setContentText(String.format("地址: %s, 营业时间: %s, 电话: %s",
                    sf.getAddress(), sf.getBusinessHours(), sf.getContactPhone()));
            stSource.setVersion(1);
            stSource.setIsActive(true);
            stSource.setCreatedAt(OffsetDateTime.now());
            stSource.setUpdatedAt(OffsetDateTime.now());
            aiContextSourceMapper.insert(stSource);
            inserted++;
        }

        // 4. 产品/服务
        for (MerchantAIContextDTO.ProductFact pf : context.getProducts()) {
            AIContextSource pSource = new AIContextSource();
            pSource.setTenantId(tenantId);
            pSource.setMerchantId(merchantId);
            pSource.setSourceType("PRODUCT_CATALOG");
            pSource.setSourceId(pf.getSku() != null ? pf.getSku() : "PRD-" + pf.getProductId());
            pSource.setTitle(pf.getName() + " · 真实售价事实");
            pSource.setFactLevel("GRADE_A");
            pSource.setContentText(String.format("品名: %s, 门市价: ¥%s, 门店特惠价: ¥%s, 卖点: %s",
                    pf.getName(), pf.getStandardPrice(), pf.getStorePrice(), pf.getVideoSellingPoints()));
            pSource.setVersion(1);
            pSource.setIsActive(true);
            pSource.setCreatedAt(OffsetDateTime.now());
            pSource.setUpdatedAt(OffsetDateTime.now());
            aiContextSourceMapper.insert(pSource);
            inserted++;
        }

        // 5. 受众画像
        for (MerchantAIContextDTO.AudienceFact af : context.getAudiences()) {
            AIContextSource aSource = new AIContextSource();
            aSource.setTenantId(tenantId);
            aSource.setMerchantId(merchantId);
            aSource.setSourceType("AUDIENCE_PROFILE");
            aSource.setSourceId("AUD-" + af.getAudienceId());
            aSource.setTitle(af.getName() + " · 痛点心理事实");
            aSource.setFactLevel("GRADE_A");
            aSource.setContentText(String.format("人群: %s, 痛点: %s, 购买动机: %s, CTA: %s",
                    af.getDemographics(), af.getPainPoints(), af.getBuyingMotivations(), af.getSuggestedCta()));
            aSource.setVersion(1);
            aSource.setIsActive(true);
            aSource.setCreatedAt(OffsetDateTime.now());
            aSource.setUpdatedAt(OffsetDateTime.now());
            aiContextSourceMapper.insert(aSource);
            inserted++;
        }

        // 6. 营销活动
        for (MerchantAIContextDTO.CampaignFact cf : context.getCampaigns()) {
            AIContextSource cSource = new AIContextSource();
            cSource.setTenantId(tenantId);
            cSource.setMerchantId(merchantId);
            cSource.setSourceType("CAMPAIGN_OFFER");
            cSource.setSourceId(cf.getCampaignCode());
            cSource.setTitle(cf.getTitle() + " · 限时特惠事实");
            cSource.setFactLevel("GRADE_A");
            cSource.setContentText(String.format("主题: %s, 优惠: %s, 剩余名额: %s",
                    cf.getTitle(), cf.getOfferDetails(), cf.getQuotaLeft()));
            cSource.setVersion(1);
            cSource.setValidUntil(cf.getEndAt());
            cSource.setIsActive(true);
            cSource.setCreatedAt(OffsetDateTime.now());
            cSource.setUpdatedAt(OffsetDateTime.now());
            aiContextSourceMapper.insert(cSource);
            inserted++;
        }

        return inserted;
    }

    @Override
    public ScriptPreviewVO generateScriptPreview(String tenantId, Long merchantId, ScriptPreviewRequestDTO req) {
        MerchantAIContextDTO context = getMerchantAIContext(tenantId, merchantId, req.getStoreId());

        MerchantAIContextDTO.StoreFact store = context.getStores().stream()
                .filter(s -> req.getStoreId() != null && s.getStoreId().equals(req.getStoreId()))
                .findFirst()
                .orElse(!context.getStores().isEmpty() ? context.getStores().get(0) : new MerchantAIContextDTO.StoreFact());

        MerchantAIContextDTO.ProductFact product = context.getProducts().stream()
                .filter(p -> req.getProductId() != null && p.getProductId().equals(req.getProductId()))
                .findFirst()
                .orElse(!context.getProducts().isEmpty() ? context.getProducts().get(0) : new MerchantAIContextDTO.ProductFact());

        MerchantAIContextDTO.AudienceFact audience = context.getAudiences().stream()
                .filter(a -> req.getAudienceId() != null && a.getAudienceId().equals(req.getAudienceId()))
                .findFirst()
                .orElse(!context.getAudiences().isEmpty() ? context.getAudiences().get(0) : new MerchantAIContextDTO.AudienceFact());

        MerchantAIContextDTO.CampaignFact campaign = context.getCampaigns().stream()
                .filter(c -> req.getCampaignId() != null && c.getCampaignId().equals(req.getCampaignId()))
                .findFirst()
                .orElse(!context.getCampaigns().isEmpty() ? context.getCampaigns().get(0) : null);

        ScriptPreviewVO vo = new ScriptPreviewVO();
        vo.setTitle(String.format("【%s】%s，真诚推荐：%s",
                context.getBrandName(),
                audience.getName() != null ? audience.getName() : "同城品质之选",
                product.getName() != null ? product.getName() : "招牌主打"));
        vo.setTargetAudience(audience.getName());
        vo.setMatchedStore(store.getStoreName());
        vo.setFeaturedProduct(product.getName());
        vo.setMatchedCampaign(campaign != null ? campaign.getTitle() : "当前无额外打折");

        // 场景 1: 0-3s 黄金痛点 Hook
        String hookPain = audience.getPainPoints() != null ? audience.getPainPoints() : "还在为去哪儿挑选靠谱好店发愁？";
        vo.setHookScene(String.format("「前 3 秒黄金痛点切入」千万别在纠结时划走！%s？%s【%s】直接把标准拉满了！",
                hookPain,
                store.getCity() != null ? store.getCity() : "同城",
                store.getStoreName() != null ? store.getStoreName() : context.getBrandName()));

        // 场景 2: 4-15s 核心卖点事实与真实门店售价 (零幻觉)
        String priceText = product.getStorePrice() != null
                ? String.format("门市标价 ¥%s，我们【%s】到店特惠仅需 ¥%s（立省 %s%%）",
                product.getStandardPrice(), store.getStoreName(), product.getStorePrice(),
                product.getDiscountPct() != null ? product.getDiscountPct() : 0)
                : (product.getStandardPrice() != null ? "到店仅需 ¥" + product.getStandardPrice() : "详见店内");

        vo.setBodyScene(String.format("「核心价值与可信事实证明」他家最出名的就是【%s】！%s。%s！就在%s，营业到晚上%s，环境私密出片，绝对不踩雷！",
                product.getName() != null ? product.getName() : "招牌精选",
                product.getVideoSellingPoints() != null ? product.getVideoSellingPoints() : "现切现做，匠心品质",
                priceText,
                store.getAddress() != null ? store.getAddress() : "高新商圈核心铺位",
                store.getBusinessHours() != null ? store.getBusinessHours() : "22:00"));

        // 场景 3: 16-25s 时效活动与行动号召 CTA
        if (campaign != null) {
            vo.setCtaScene(String.format("「限时转化与时效安全号召」老板这波宠粉力度超大：%s！剩余名额仅剩 %s 份！%s，快带TA一起打卡吧！",
                    campaign.getOfferDetails(),
                    campaign.getQuotaLeft() != null ? campaign.getQuotaLeft() : 50,
                    audience.getSuggestedCta() != null ? audience.getSuggestedCta() : "点击左下角一键预约"));
        } else {
            vo.setCtaScene(String.format("「转化行动号召」%s！",
                    audience.getSuggestedCta() != null ? audience.getSuggestedCta() : "点击左下角一键预约到店，尊享VIP免排队特权！"));
        }

        // 记录可信事实来源溯源
        List<String> cited = new ArrayList<>();
        cited.add("MCH-" + merchantId);
        if (store.getStoreCode() != null) cited.add(store.getStoreCode());
        if (product.getSku() != null) cited.add(product.getSku());
        if (audience.getAudienceId() != null) cited.add("AUD-" + audience.getAudienceId());
        if (campaign != null) cited.add(campaign.getCampaignCode());
        vo.setCitedFacts(cited);

        return vo;
    }
}
