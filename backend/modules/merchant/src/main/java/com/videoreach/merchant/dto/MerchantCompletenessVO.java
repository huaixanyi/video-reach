package com.videoreach.merchant.dto;

import java.util.List;

public class MerchantCompletenessVO {

    private Long merchantId;
    private Integer score;
    private String level;
    private List<String> missingItems;
    private String advice;

    public MerchantCompletenessVO() {}

    public MerchantCompletenessVO(Long merchantId, Integer score, String level, List<String> missingItems, String advice) {
        this.merchantId = merchantId;
        this.score = score;
        this.level = level;
        this.missingItems = missingItems;
        this.advice = advice;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public List<String> getMissingItems() {
        return missingItems;
    }

    public void setMissingItems(List<String> missingItems) {
        this.missingItems = missingItems;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }
}
