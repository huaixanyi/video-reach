package com.videoreach.system.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.system.dto.AssignRoleMenusDTO;
import com.videoreach.system.dto.CreateRoleDTO;
import com.videoreach.system.dto.UpdateRoleDTO;
import com.videoreach.system.service.RbacApplicationService;
import com.videoreach.system.vo.SysRoleVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 13.2 角色管理与角色关联菜单控制器
 */
@RestController
@RequestMapping("/api/v1/system/roles")
public class RoleController {

    private final RbacApplicationService rbacService;

    public RoleController(RbacApplicationService rbacService) {
        this.rbacService = rbacService;
    }

    /**
     * 查询角色列表
     */
    @GetMapping
    public Result<List<SysRoleVO>> listRoles(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(rbacService.listRoles(tenantId));
    }

    /**
     * 获取当前操作人有权分配的角色列表
     */
    @GetMapping("/assignable")
    public Result<List<SysRoleVO>> getAssignableRoles(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId) {
        return Result.success(rbacService.getAssignableRoles(tenantId));
    }

    /**
     * 获取角色详情
     */
    @GetMapping("/{id}")
    public Result<SysRoleVO> getRoleById(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id) {
        return Result.success(rbacService.getRoleById(tenantId, id));
    }

    /**
     * 新建角色
     */
    @PostMapping
    public Result<SysRoleVO> createRole(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody CreateRoleDTO dto) {
        return Result.success(rbacService.createRole(tenantId, dto));
    }

    /**
     * 编辑角色基本信息
     */
    @PutMapping("/{id}")
    public Result<SysRoleVO> updateRole(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id,
            @RequestBody UpdateRoleDTO dto) {
        return Result.success(rbacService.updateRole(tenantId, id, dto));
    }

    /**
     * 删除角色
     */
    @DeleteMapping("/{id}")
    public Result<Map<String, Object>> deleteRole(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id) {
        rbacService.deleteRole(tenantId, id);
        return Result.success(Map.of("id", id, "message", "角色已删除"));
    }

    /**
     * 角色关联菜单管理：获取角色已被赋予的菜单权限 ID 列表
     */
    @GetMapping("/{id}/menus")
    public Result<List<Long>> getRoleMenuIds(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id) {
        return Result.success(rbacService.getRoleMenuIds(tenantId, id));
    }

    /**
     * 角色关联菜单管理：为角色分配菜单权限
     */
    @PostMapping("/{id}/menus")
    public Result<Map<String, Object>> assignRoleMenus(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id,
            @Valid @RequestBody AssignRoleMenusDTO dto) {
        rbacService.assignRoleMenus(tenantId, id, dto.getMenuIds());
        return Result.success(Map.of(
            "roleId", id,
            "assignedCount", dto.getMenuIds().size(),
            "message", "角色菜单权限配置已成功保存！"
        ));
    }
}
