package com.videoreach.system.controller;

import com.videoreach.common.core.result.Result;
import com.videoreach.common.web.context.TenantContext;
import com.videoreach.system.dto.CreateMenuDTO;
import com.videoreach.system.dto.UpdateMenuDTO;
import com.videoreach.system.service.RbacApplicationService;
import com.videoreach.system.vo.SysMenuVO;
import jakarta.validation.Valid;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 13.3 菜单与权限管理控制器
 */
@RestController
@RequestMapping("/api/v1/system/menus")
public class MenuController {

    private final RbacApplicationService rbacService;

    public MenuController(RbacApplicationService rbacService) {
        this.rbacService = rbacService;
    }

    /**
     * 查询菜单列表（扁平列表）
     */
    @GetMapping
    public Result<List<SysMenuVO>> listMenus() {
        return Result.success(rbacService.listMenus());
    }

    /**
     * 查询菜单层级树结构
     */
    @GetMapping("/tree")
    public Result<List<SysMenuVO>> getMenuTree() {
        return Result.success(rbacService.getMenuTree());
    }

    /**
     * 获取当前登录用户可访问的菜单编码清单
     */
    @GetMapping("/user-menus")
    public Result<List<String>> getCurrentUserMenuCodes(
            @RequestHeader(name = "X-Tenant-Id", required = false) String tenantId) {
        String uIdStr = TenantContext.getUserId();
        Long userId = 1L;
        if (StringUtils.hasText(uIdStr)) {
            try {
                userId = Long.parseLong(uIdStr);
            } catch (Exception ignored) {}
        }
        return Result.success(rbacService.getUserPermittedMenuCodes(tenantId, userId));
    }

    /**
     * 新增菜单或权限按钮
     */
    @PostMapping
    public Result<SysMenuVO> createMenu(@Valid @RequestBody CreateMenuDTO dto) {
        return Result.success(rbacService.createMenu(dto));
    }

    /**
     * 编辑更新菜单
     */
    @PutMapping("/{id}")
    public Result<SysMenuVO> updateMenu(
            @PathVariable("id") Long id,
            @RequestBody UpdateMenuDTO dto) {
        return Result.success(rbacService.updateMenu(id, dto));
    }

    /**
     * 删除菜单项
     */
    @DeleteMapping("/{id}")
    public Result<Map<String, Object>> deleteMenu(@PathVariable("id") Long id) {
        rbacService.deleteMenu(id);
        return Result.success(Map.of("id", id, "message", "菜单已删除"));
    }
}
