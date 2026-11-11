package com.videoreach.system.vo;

import java.io.Serializable;

public class StoreInfoVO implements Serializable {

    private Long merchantId;
    private String merchantName;
    private String brandName;
    private String storeName;

    public StoreInfoVO() {}

    public StoreInfoVO(Long merchantId, String merchantName, String brandName, String storeName) {
        this.merchantId = merchantId;
        this.merchantName = merchantName;
        this.brandName = brandName;
        this.storeName = storeName;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }
}
