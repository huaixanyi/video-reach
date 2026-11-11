package com.videoreach.system.vo;

import java.io.Serializable;

public class TenantInfoVO implements Serializable {

    private String id;
    private String name;
    private String planTier;

    public TenantInfoVO() {}

    public TenantInfoVO(String id, String name, String planTier) {
        this.id = id;
        this.name = name;
        this.planTier = planTier;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPlanTier() {
        return planTier;
    }

    public void setPlanTier(String planTier) {
        this.planTier = planTier;
    }
}
