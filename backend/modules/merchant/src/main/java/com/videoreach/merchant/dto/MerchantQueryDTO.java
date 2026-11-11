package com.videoreach.merchant.dto;

public class MerchantQueryDTO {

    private String keyword;
    private String status;
    private String industryCategory;
    private String city;
    private Integer minCompleteness;
    private Integer page = 1;
    private Integer size = 10;

    public MerchantQueryDTO() {}

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getIndustryCategory() {
        return industryCategory;
    }

    public void setIndustryCategory(String industryCategory) {
        this.industryCategory = industryCategory;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Integer getMinCompleteness() {
        return minCompleteness;
    }

    public void setMinCompleteness(Integer minCompleteness) {
        this.minCompleteness = minCompleteness;
    }

    public Integer getPage() {
        return page != null && page > 0 ? page : 1;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size != null && size > 0 && size <= 100 ? size : 10;
    }

    public void setSize(Integer size) {
        this.size = size;
    }
}
