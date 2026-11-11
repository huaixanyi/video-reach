package com.videoreach.merchant.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 商家 AI 经营资料全景聚合 DTO (Fact Hub Package)
 * 供下游 AI 选题、分镜头脚本生成、Prompt 工程直接引用。
 */
public class MerchantAIContextDTO {

    private Long merchantId;
    private String merchantName;
    private String brandName;
    private String industry;
    private String city;
    private String overallFactGrade; // GRADE_A
    private int totalFactCount;
    private OffsetDateTime aggregatedAt;

    private BrandVoiceFact brandVoice;
    private List<StoreFact> stores = new ArrayList<>();
    private List<ProductFact> products = new ArrayList<>();
    private List<AudienceFact> audiences = new ArrayList<>();
    private List<CampaignFact> campaigns = new ArrayList<>();

    private String markdownContext; // 格式化好的完整 Markdown 提示词注入文本

    public MerchantAIContextDTO() {
        this.overallFactGrade = "GRADE_A";
        this.aggregatedAt = OffsetDateTime.now();
    }

    public static class BrandVoiceFact {
        private String brandName;
        private String slogan;
        private String toneOfVoice;
        private String primaryColor;
        private String secondaryColor;
        private String accentColor;
        private List<String> recommendedKeywords = new ArrayList<>();
        private List<String> forbiddenKeywords = new ArrayList<>();
        private String watermarkRules;

        public BrandVoiceFact() {}

        public String getBrandName() { return brandName; }
        public void setBrandName(String brandName) { this.brandName = brandName; }
        public String getSlogan() { return slogan; }
        public void setSlogan(String slogan) { this.slogan = slogan; }
        public String getToneOfVoice() { return toneOfVoice; }
        public void setToneOfVoice(String toneOfVoice) { this.toneOfVoice = toneOfVoice; }
        public String getPrimaryColor() { return primaryColor; }
        public void setPrimaryColor(String primaryColor) { this.primaryColor = primaryColor; }
        public String getSecondaryColor() { return secondaryColor; }
        public void setSecondaryColor(String secondaryColor) { this.secondaryColor = secondaryColor; }
        public String getAccentColor() { return accentColor; }
        public void setAccentColor(String accentColor) { this.accentColor = accentColor; }
        public List<String> getRecommendedKeywords() { return recommendedKeywords; }
        public void setRecommendedKeywords(List<String> recommendedKeywords) { this.recommendedKeywords = recommendedKeywords; }
        public List<String> getForbiddenKeywords() { return forbiddenKeywords; }
        public void setForbiddenKeywords(List<String> forbiddenKeywords) { this.forbiddenKeywords = forbiddenKeywords; }
        public String getWatermarkRules() { return watermarkRules; }
        public void setWatermarkRules(String watermarkRules) { this.watermarkRules = watermarkRules; }
    }

    public static class StoreFact {
        private Long storeId;
        private String storeCode;
        private String storeName;
        private String city;
        private String district;
        private String address;
        private String businessHours;
        private String timezone;
        private String contactPhone;
        private BigDecimal latitude;
        private BigDecimal longitude;

        public StoreFact() {}

        public Long getStoreId() { return storeId; }
        public void setStoreId(Long storeId) { this.storeId = storeId; }
        public String getStoreCode() { return storeCode; }
        public void setStoreCode(String storeCode) { this.storeCode = storeCode; }
        public String getStoreName() { return storeName; }
        public void setStoreName(String storeName) { this.storeName = storeName; }
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }
        public String getDistrict() { return district; }
        public void setDistrict(String district) { this.district = district; }
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
        public String getBusinessHours() { return businessHours; }
        public void setBusinessHours(String businessHours) { this.businessHours = businessHours; }
        public String getTimezone() { return timezone; }
        public void setTimezone(String timezone) { this.timezone = timezone; }
        public String getContactPhone() { return contactPhone; }
        public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
        public BigDecimal getLatitude() { return latitude; }
        public void setLatitude(BigDecimal latitude) { this.latitude = latitude; }
        public BigDecimal getLongitude() { return longitude; }
        public void setLongitude(BigDecimal longitude) { this.longitude = longitude; }
    }

    public static class ProductFact {
        private Long productId;
        private String itemType; // PRODUCT or SERVICE
        private String sku;
        private String name;
        private String category;
        private BigDecimal standardPrice;
        private BigDecimal storePrice;
        private Integer discountPct;
        private String videoSellingPoints;
        private Boolean isRecommended;

        public ProductFact() {}

        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public String getItemType() { return itemType; }
        public void setItemType(String itemType) { this.itemType = itemType; }
        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public BigDecimal getStandardPrice() { return standardPrice; }
        public void setStandardPrice(BigDecimal standardPrice) { this.standardPrice = standardPrice; }
        public BigDecimal getStorePrice() { return storePrice; }
        public void setStorePrice(BigDecimal storePrice) { this.storePrice = storePrice; }
        public Integer getDiscountPct() { return discountPct; }
        public void setDiscountPct(Integer discountPct) { this.discountPct = discountPct; }
        public String getVideoSellingPoints() { return videoSellingPoints; }
        public void setVideoSellingPoints(String videoSellingPoints) { this.videoSellingPoints = videoSellingPoints; }
        public Boolean getIsRecommended() { return isRecommended; }
        public void setIsRecommended(Boolean isRecommended) { this.isRecommended = isRecommended; }
    }

    public static class AudienceFact {
        private Long audienceId;
        private String name;
        private String demographics;
        private String painPoints;
        private String buyingMotivations;
        private String hesitations;
        private String suggestedCta;

        public AudienceFact() {}

        public Long getAudienceId() { return audienceId; }
        public void setAudienceId(Long audienceId) { this.audienceId = audienceId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getDemographics() { return demographics; }
        public void setDemographics(String demographics) { this.demographics = demographics; }
        public String getPainPoints() { return painPoints; }
        public void setPainPoints(String painPoints) { this.painPoints = painPoints; }
        public String getBuyingMotivations() { return buyingMotivations; }
        public void setBuyingMotivations(String buyingMotivations) { this.buyingMotivations = buyingMotivations; }
        public String getHesitations() { return hesitations; }
        public void setHesitations(String hesitations) { this.hesitations = hesitations; }
        public String getSuggestedCta() { return suggestedCta; }
        public void setSuggestedCta(String suggestedCta) { this.suggestedCta = suggestedCta; }
    }

    public static class CampaignFact {
        private Long campaignId;
        private String campaignCode;
        private String title;
        private String offerType;
        private String offerDetails;
        private OffsetDateTime startAt;
        private OffsetDateTime endAt;
        private Boolean isCurrentlyValid;
        private Integer quotaLeft;

        public CampaignFact() {}

        public Long getCampaignId() { return campaignId; }
        public void setCampaignId(Long campaignId) { this.campaignId = campaignId; }
        public String getCampaignCode() { return campaignCode; }
        public void setCampaignCode(String campaignCode) { this.campaignCode = campaignCode; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getOfferType() { return offerType; }
        public void setOfferType(String offerType) { this.offerType = offerType; }
        public String getOfferDetails() { return offerDetails; }
        public void setOfferDetails(String offerDetails) { this.offerDetails = offerDetails; }
        public OffsetDateTime getStartAt() { return startAt; }
        public void setStartAt(OffsetDateTime startAt) { this.startAt = startAt; }
        public OffsetDateTime getEndAt() { return endAt; }
        public void setEndAt(OffsetDateTime endAt) { this.endAt = endAt; }
        public Boolean getIsCurrentlyValid() { return isCurrentlyValid; }
        public void setIsCurrentlyValid(Boolean isCurrentlyValid) { this.isCurrentlyValid = isCurrentlyValid; }
        public Integer getQuotaLeft() { return quotaLeft; }
        public void setQuotaLeft(Integer quotaLeft) { this.quotaLeft = quotaLeft; }
    }

    // Getters and Setters
    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }
    public String getMerchantName() { return merchantName; }
    public void setMerchantName(String merchantName) { this.merchantName = merchantName; }
    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }
    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getOverallFactGrade() { return overallFactGrade; }
    public void setOverallFactGrade(String overallFactGrade) { this.overallFactGrade = overallFactGrade; }
    public int getTotalFactCount() { return totalFactCount; }
    public void setTotalFactCount(int totalFactCount) { this.totalFactCount = totalFactCount; }
    public OffsetDateTime getAggregatedAt() { return aggregatedAt; }
    public void setAggregatedAt(OffsetDateTime aggregatedAt) { this.aggregatedAt = aggregatedAt; }
    public BrandVoiceFact getBrandVoice() { return brandVoice; }
    public void setBrandVoice(BrandVoiceFact brandVoice) { this.brandVoice = brandVoice; }
    public List<StoreFact> getStores() { return stores; }
    public void setStores(List<StoreFact> stores) { this.stores = stores; }
    public List<ProductFact> getProducts() { return products; }
    public void setProducts(List<ProductFact> products) { this.products = products; }
    public List<AudienceFact> getAudiences() { return audiences; }
    public void setAudiences(List<AudienceFact> audiences) { this.audiences = audiences; }
    public List<CampaignFact> getCampaigns() { return campaigns; }
    public void setCampaigns(List<CampaignFact> campaigns) { this.campaigns = campaigns; }
    public String getMarkdownContext() { return markdownContext; }
    public void setMarkdownContext(String markdownContext) { this.markdownContext = markdownContext; }
}
