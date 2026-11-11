package com.videoreach.analytics.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.time.OffsetDateTime;

/**
 * 跨门店获客效率对比实体 (an_store_performance)
 */
@TableName("an_store_performance")
public class StorePerformance {

    @TableId(type = IdType.INPUT)
    private String id;

    private String tenantId;
    private Long merchantId;
    private Long storeId;
    private String storeName;
    private Long viewsCount;
    private Integer leadsCount;
    private Integer storeVisitsCount;
    private Double cpl;
    private Double gmv;
    private Double roi;
    private Integer rankOrder;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public StorePerformance() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public Long getMerchantId() { return merchantId; }
    public void setMerchantId(Long merchantId) { this.merchantId = merchantId; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }

    public Long getViewsCount() { return viewsCount; }
    public void setViewsCount(Long viewsCount) { this.viewsCount = viewsCount; }

    public Integer getLeadsCount() { return leadsCount; }
    public void setLeadsCount(Integer leadsCount) { this.leadsCount = leadsCount; }

    public Integer getStoreVisitsCount() { return storeVisitsCount; }
    public void setStoreVisitsCount(Integer storeVisitsCount) { this.storeVisitsCount = storeVisitsCount; }

    public Double getCpl() { return cpl; }
    public void setCpl(Double cpl) { this.cpl = cpl; }

    public Double getGmv() { return gmv; }
    public void setGmv(Double gmv) { this.gmv = gmv; }

    public Double getRoi() { return roi; }
    public void setRoi(Double roi) { this.roi = roi; }

    public Integer getRankOrder() { return rankOrder; }
    public void setRankOrder(Integer rankOrder) { this.rankOrder = rankOrder; }

    public OffsetDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(OffsetDateTime createdAt) { this.createdAt = createdAt; }

    public OffsetDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(OffsetDateTime updatedAt) { this.updatedAt = updatedAt; }
}
