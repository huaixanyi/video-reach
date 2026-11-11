package com.videoreach.system.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.system.dto.CreateUserDTO;
import com.videoreach.system.dto.ResetPasswordDTO;
import com.videoreach.system.dto.UpdateUserDTO;
import com.videoreach.system.service.RbacApplicationService;
import com.videoreach.system.vo.SysUserItemVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 13.1 用户管理控制器
 */
@RestController
@RequestMapping("/api/v1/system/users")
public class UserController {

    private final RbacApplicationService rbacService;

    public UserController(RbacApplicationService rbacService) {
        this.rbacService = rbacService;
    }

    /**
     * 查询用户列表
     */
    @GetMapping
    public Result<List<SysUserItemVO>> listUsers(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @RequestParam(name = "keyword", required = false) String keyword,
            @RequestParam(name = "role", required = false) String role,
            @RequestParam(name = "status", required = false) String status) {
        return Result.success(rbacService.listUsers(tenantId, keyword, role, status));
    }

    /**
     * 获取用户详情
     */
    @GetMapping("/{id}")
    public Result<SysUserItemVO> getUserById(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id) {
        return Result.success(rbacService.getUserById(tenantId, id));
    }

    /**
     * 新建企业员工用户
     */
    @PostMapping
    public Result<SysUserItemVO> createUser(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @Valid @RequestBody CreateUserDTO dto) {
        return Result.success(rbacService.createUser(tenantId, dto));
    }

    /**
     * 编辑更新用户
     */
    @PutMapping("/{id}")
    public Result<SysUserItemVO> updateUser(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id,
            @RequestBody UpdateUserDTO dto) {
        return Result.success(rbacService.updateUser(tenantId, id, dto));
    }

    /**
     * 启停用户状态
     */
    @PutMapping("/{id}/status")
    public Result<Map<String, Object>> updateUserStatus(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id,
            @RequestParam("status") String status) {
        rbacService.updateUserStatus(tenantId, id, status);
        return Result.success(Map.of("id", id, "status", status, "message", "用户状态变更成功"));
    }

    /**
     * 重置用户登录密码
     */
    @PutMapping("/{id}/password")
    public Result<Map<String, Object>> resetPassword(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id,
            @Valid @RequestBody ResetPasswordDTO dto) {
        rbacService.resetPassword(tenantId, id, dto.getNewPassword());
        return Result.success(Map.of("id", id, "message", "密码重置成功"));
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public Result<Map<String, Object>> deleteUser(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId,
            @PathVariable("id") Long id) {
        rbacService.deleteUser(tenantId, id);
        return Result.success(Map.of("id", id, "message", "用户已删除"));
    }
}
