package com.videoreach.system.vo;

import java.io.Serializable;

public class CreditsInfoVO implements Serializable {

    private Integer total;
    private Integer used;
    private Integer remaining;

    public CreditsInfoVO() {}

    public CreditsInfoVO(Integer total, Integer used, Integer remaining) {
        this.total = total;
        this.used = used;
        this.remaining = remaining;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getUsed() {
        return used;
    }

    public void setUsed(Integer used) {
        this.used = used;
    }

    public Integer getRemaining() {
        return remaining;
    }

    public void setRemaining(Integer remaining) {
        this.remaining = remaining;
    }
}
