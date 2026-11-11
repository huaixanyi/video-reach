package com.videoreach.crm.dto;

import java.math.BigDecimal;

/**
 * CRM 获客线索大盘总览VO
 */
public class CrmOverviewVO {
    private Integer totalLeads;
    private Integer newLeads;
    private Integer contactedLeads;
    private Integer reservedLeads;
    private Integer wonLeads;
    private BigDecimal highIntentRate;
    private BigDecimal conversionRate;
    private String avgResponseMinutes;

    public CrmOverviewVO() {}

    public Integer getTotalLeads() {
        return totalLeads;
    }

    public void setTotalLeads(Integer totalLeads) {
        this.totalLeads = totalLeads;
    }

    public Integer getNewLeads() {
        return newLeads;
    }

    public void setNewLeads(Integer newLeads) {
        this.newLeads = newLeads;
    }

    public Integer getContactedLeads() {
        return contactedLeads;
    }

    public void setContactedLeads(Integer contactedLeads) {
        this.contactedLeads = contactedLeads;
    }

    public Integer getReservedLeads() {
        return reservedLeads;
    }

    public void setReservedLeads(Integer reservedLeads) {
        this.reservedLeads = reservedLeads;
    }

    public Integer getWonLeads() {
        return wonLeads;
    }

    public void setWonLeads(Integer wonLeads) {
        this.wonLeads = wonLeads;
    }

    public BigDecimal getHighIntentRate() {
        return highIntentRate;
    }

    public void setHighIntentRate(BigDecimal highIntentRate) {
        this.highIntentRate = highIntentRate;
    }

    public BigDecimal getConversionRate() {
        return conversionRate;
    }

    public void setConversionRate(BigDecimal conversionRate) {
        this.conversionRate = conversionRate;
    }

    public String getAvgResponseMinutes() {
        return avgResponseMinutes;
    }

    public void setAvgResponseMinutes(String avgResponseMinutes) {
        this.avgResponseMinutes = avgResponseMinutes;
    }
}
