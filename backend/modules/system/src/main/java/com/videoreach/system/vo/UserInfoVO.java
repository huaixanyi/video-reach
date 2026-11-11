package com.videoreach.system.vo;

import java.io.Serializable;

public class UserInfoVO implements Serializable {

    private Long id;
    private String username;
    private String phone;
    private String role;
    private String status;

    public UserInfoVO() {}

    public UserInfoVO(Long id, String username, String phone, String role, String status) {
        this.id = id;
        this.username = username;
        this.phone = phone;
        this.role = role;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
