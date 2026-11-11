package com.videoreach.system.dto;

import java.io.Serializable;
import java.util.List;

public class UpdateRoleDTO implements Serializable {

    private String roleName;

    private String description;

    private String status;

    private List<Long> menuIds;

    public UpdateRoleDTO() {}

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Long> getMenuIds() {
        return menuIds;
    }

    public void setMenuIds(List<Long> menuIds) {
        this.menuIds = menuIds;
    }
}
