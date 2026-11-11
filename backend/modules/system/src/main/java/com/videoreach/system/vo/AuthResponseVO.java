package com.videoreach.system.vo;

import java.io.Serializable;

public class AuthResponseVO implements Serializable {

    private String token;
    private String tokenType; // "Bearer"
    private Long expiresIn;
    private UserInfoVO user;
    private TenantInfoVO tenant;
    private StoreInfoVO store;
    private CreditsInfoVO credits;

    public AuthResponseVO() {
        this.tokenType = "Bearer";
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public UserInfoVO getUser() {
        return user;
    }

    public void setUser(UserInfoVO user) {
        this.user = user;
    }

    public TenantInfoVO getTenant() {
        return tenant;
    }

    public void setTenant(TenantInfoVO tenant) {
        this.tenant = tenant;
    }

    public StoreInfoVO getStore() {
        return store;
    }

    public void setStore(StoreInfoVO store) {
        this.store = store;
    }

    public CreditsInfoVO getCredits() {
        return credits;
    }

    public void setCredits(CreditsInfoVO credits) {
        this.credits = credits;
    }
}
