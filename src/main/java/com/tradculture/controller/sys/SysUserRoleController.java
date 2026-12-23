package com.tradculture.controller.sys;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.sys.SysUserRole;
import com.tradculture.service.sys.SysUserRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户与角色多对多 接口。
 */
@RestController
@RequestMapping("/api/sys/sys-user-role")
@RequiredArgsConstructor
@Tag(name = "系统管理 - 用户与角色多对多")
public class SysUserRoleController {

    private final SysUserRoleService sysUserRoleService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<SysUserRole>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long roleId) {
        LambdaQueryWrapper<SysUserRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, SysUserRole::getUserId, userId);
        wrapper.eq(roleId != null, SysUserRole::getRoleId, roleId);
        wrapper.orderByDesc(SysUserRole::getCreatedAt);
        return Result.success(PageResult.of(sysUserRoleService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<SysUserRole>> list() {
        return Result.success(sysUserRoleService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<SysUserRole> getById(@PathVariable Long id) {
        return Result.success(sysUserRoleService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody SysUserRole entity) {
        return sysUserRoleService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody SysUserRole entity) {
        return sysUserRoleService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return sysUserRoleService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<SysUserRole>> listByUserId(@RequestParam Long userId) {
        return Result.success(sysUserRoleService.listByUserId(userId));
    }

    /**
     * 根据 role_id 查询列表。
     */
    @GetMapping("/list-by-role-id")
    @Operation(summary = "根据 role_id 查询列表")
    public Result<List<SysUserRole>> listByRoleId(@RequestParam Long roleId) {
        return Result.success(sysUserRoleService.listByRoleId(roleId));
    }
}