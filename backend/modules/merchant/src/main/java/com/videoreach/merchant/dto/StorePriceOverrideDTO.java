package com.videoreach.merchant.dto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class StorePriceOverrideDTO {
    private Long storeId;
    private Long itemId; // productId or serviceId
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String stockStatus; // IN_STOCK, OUT_OF_STOCK
    private String bookingRule;
    private String status; // ON_SALE, OFF_SALE
    private OffsetDateTime validFrom;
    private OffsetDateTime validTo;

    public StorePriceOverrideDTO() {
    }

    public Long getStoreId() {
        return storeId;
    }

    public void setStoreId(Long storeId) {
        this.storeId = storeId;
    }

    public Long getItemId() {
        return itemId;
    }

    public void setItemId(Long itemId) {
        this.itemId = itemId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getOriginalPrice() {
        return originalPrice;
    }

    public void setOriginalPrice(BigDecimal originalPrice) {
        this.originalPrice = originalPrice;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
    }

    public String getBookingRule() {
        return bookingRule;
    }

    public void setBookingRule(String bookingRule) {
        this.bookingRule = bookingRule;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public OffsetDateTime getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(OffsetDateTime validFrom) {
        this.validFrom = validFrom;
    }

    public OffsetDateTime getValidTo() {
        return validTo;
    }

    public void setValidTo(OffsetDateTime validTo) {
        this.validTo = validTo;
    }
}
