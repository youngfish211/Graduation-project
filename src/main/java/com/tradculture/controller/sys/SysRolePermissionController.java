package com.tradculture.controller.sys;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.sys.SysRolePermission;
import com.tradculture.service.sys.SysRolePermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色与权限多对多 接口。
 */
@RestController
@RequestMapping("/api/sys/sys-role-permission")
@RequiredArgsConstructor
@Tag(name = "系统管理 - 角色与权限多对多")
public class SysRolePermissionController {

    private final SysRolePermissionService sysRolePermissionService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<SysRolePermission>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long roleId,
            @RequestParam(required = false) Long permissionId) {
        LambdaQueryWrapper<SysRolePermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(roleId != null, SysRolePermission::getRoleId, roleId);
        wrapper.eq(permissionId != null, SysRolePermission::getPermissionId, permissionId);
        wrapper.orderByDesc(SysRolePermission::getCreatedAt);
        return Result.success(PageResult.of(sysRolePermissionService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<SysRolePermission>> list() {
        return Result.success(sysRolePermissionService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<SysRolePermission> getById(@PathVariable Long id) {
        return Result.success(sysRolePermissionService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody SysRolePermission entity) {
        return sysRolePermissionService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody SysRolePermission entity) {
        return sysRolePermissionService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return sysRolePermissionService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 role_id 查询列表。
     */
    @GetMapping("/list-by-role-id")
    @Operation(summary = "根据 role_id 查询列表")
    public Result<List<SysRolePermission>> listByRoleId(@RequestParam Long roleId) {
        return Result.success(sysRolePermissionService.listByRoleId(roleId));
    }

    /**
     * 根据 permission_id 查询列表。
     */
    @GetMapping("/list-by-permission-id")
    @Operation(summary = "根据 permission_id 查询列表")
    public Result<List<SysRolePermission>> listByPermissionId(@RequestParam Long permissionId) {
        return Result.success(sysRolePermissionService.listByPermissionId(permissionId));
    }
}