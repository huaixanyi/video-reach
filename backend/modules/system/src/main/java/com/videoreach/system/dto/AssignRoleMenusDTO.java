package com.videoreach.system.dto;

import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

public class AssignRoleMenusDTO implements Serializable {

    @NotNull(message = "菜单权限ID列表不能为空")
    private List<Long> menuIds;

    public AssignRoleMenusDTO() {}

    public List<Long> getMenuIds() {
        return menuIds;
    }

    public void setMenuIds(List<Long> menuIds) {
        this.menuIds = menuIds;
    }
}
