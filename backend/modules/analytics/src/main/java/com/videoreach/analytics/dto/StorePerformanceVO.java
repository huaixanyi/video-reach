package com.videoreach.analytics.dto;

import java.io.Serializable;

public class StorePerformanceVO implements Serializable {

    private String id;
    private Long storeId;
    private String storeName;
    private Long viewsCount;
    private String formattedViewsCount;
    private Integer leadsCount;
    private Integer storeVisitsCount;
    private Double cpl;
    private String formattedCpl;
    private Double gmv;
    private String formattedGmv;
    private Double roi;
    private Integer rankOrder;

    public StorePerformanceVO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Long getStoreId() { return storeId; }
    public void setStoreId(Long storeId) { this.storeId = storeId; }

    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }

    public Long getViewsCount() { return viewsCount; }
    public void setViewsCount(Long viewsCount) { this.viewsCount = viewsCount; }

    public String getFormattedViewsCount() { return formattedViewsCount; }
    public void setFormattedViewsCount(String formattedViewsCount) { this.formattedViewsCount = formattedViewsCount; }

    public Integer getLeadsCount() { return leadsCount; }
    public void setLeadsCount(Integer leadsCount) { this.leadsCount = leadsCount; }

    public Integer getStoreVisitsCount() { return storeVisitsCount; }
    public void setStoreVisitsCount(Integer storeVisitsCount) { this.storeVisitsCount = storeVisitsCount; }

    public Double getCpl() { return cpl; }
    public void setCpl(Double cpl) { this.cpl = cpl; }

    public String getFormattedCpl() { return formattedCpl; }
    public void setFormattedCpl(String formattedCpl) { this.formattedCpl = formattedCpl; }

    public Double getGmv() { return gmv; }
    public void setGmv(Double gmv) { this.gmv = gmv; }

    public String getFormattedGmv() { return formattedGmv; }
    public void setFormattedGmv(String formattedGmv) { this.formattedGmv = formattedGmv; }

    public Double getRoi() { return roi; }
    public void setRoi(Double roi) { this.roi = roi; }

    public Integer getRankOrder() { return rankOrder; }
    public void setRankOrder(Integer rankOrder) { this.rankOrder = rankOrder; }
}
