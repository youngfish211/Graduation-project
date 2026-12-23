package com.tradculture.controller.sys;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.sys.SysPermission;
import com.tradculture.service.sys.SysPermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 权限表 接口。
 */
@RestController
@RequestMapping("/api/sys/sys-permission")
@RequiredArgsConstructor
@Tag(name = "系统管理 - 权限表")
public class SysPermissionController {

    private final SysPermissionService sysPermissionService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<SysPermission>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) String permissionCode,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<SysPermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(org.springframework.util.StringUtils.hasText(permissionCode), SysPermission::getPermissionCode, permissionCode);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(SysPermission::getPermissionCode, keyword));
        }
        wrapper.orderByDesc(SysPermission::getCreatedAt);
        return Result.success(PageResult.of(sysPermissionService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<SysPermission>> list() {
        return Result.success(sysPermissionService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<SysPermission> getById(@PathVariable Long id) {
        return Result.success(sysPermissionService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody SysPermission entity) {
        return sysPermissionService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody SysPermission entity) {
        return sysPermissionService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return sysPermissionService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 permission_code 查询单条记录。
     */
    @GetMapping("/get-by-permission-code")
    @Operation(summary = "根据 permission_code 查询单条记录")
    public Result<SysPermission> getByPermissionCode(@RequestParam String permissionCode) {
        return Result.success(sysPermissionService.getByPermissionCode(permissionCode));
    }
}