package com.tradculture.controller.sys;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.sys.SysRole;
import com.tradculture.service.sys.SysRoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 角色字典表 接口。
 */
@RestController
@RequestMapping("/api/sys/sys-role")
@RequiredArgsConstructor
@Tag(name = "系统管理 - 角色字典表")
public class SysRoleController {

    private final SysRoleService sysRoleService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<SysRole>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String roleCode,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, SysRole::getStatus, status);
        wrapper.like(org.springframework.util.StringUtils.hasText(roleCode), SysRole::getRoleCode, roleCode);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(SysRole::getRoleCode, keyword));
        }
        wrapper.orderByDesc(SysRole::getCreatedAt);
        return Result.success(PageResult.of(sysRoleService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<SysRole>> list() {
        return Result.success(sysRoleService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<SysRole> getById(@PathVariable Long id) {
        return Result.success(sysRoleService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody SysRole entity) {
        return sysRoleService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody SysRole entity) {
        return sysRoleService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return sysRoleService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 role_code 查询单条记录。
     */
    @GetMapping("/get-by-role-code")
    @Operation(summary = "根据 role_code 查询单条记录")
    public Result<SysRole> getByRoleCode(@RequestParam String roleCode) {
        return Result.success(sysRoleService.getByRoleCode(roleCode));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<SysRole>> listByStatus(@RequestParam Integer status) {
        return Result.success(sysRoleService.listByStatus(status));
    }
}