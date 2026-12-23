package com.tradculture.controller.sys;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.sys.SysUser;
import com.tradculture.service.sys.SysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 账号认证主表 接口。
 */
@RestController
@RequestMapping("/api/sys/sys-user")
@RequiredArgsConstructor
@Tag(name = "系统管理 - 账号认证主表")
public class SysUserController {

    private final SysUserService sysUserService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<SysUser>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, SysUser::getStatus, status);
        wrapper.like(org.springframework.util.StringUtils.hasText(username), SysUser::getUsername, username);
        wrapper.like(org.springframework.util.StringUtils.hasText(email), SysUser::getEmail, email);
        wrapper.like(org.springframework.util.StringUtils.hasText(phone), SysUser::getPhone, phone);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(SysUser::getUsername, keyword));
        }
        wrapper.orderByDesc(SysUser::getCreatedAt);
        return Result.success(PageResult.of(sysUserService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<SysUser>> list() {
        return Result.success(sysUserService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<SysUser> getById(@PathVariable Long id) {
        return Result.success(sysUserService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody SysUser entity) {
        return sysUserService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody SysUser entity) {
        return sysUserService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return sysUserService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 username 查询单条记录。
     */
    @GetMapping("/get-by-username")
    @Operation(summary = "根据 username 查询单条记录")
    public Result<SysUser> getByUsername(@RequestParam String username) {
        return Result.success(sysUserService.getByUsername(username));
    }

    /**
     * 根据 email 查询单条记录。
     */
    @GetMapping("/get-by-email")
    @Operation(summary = "根据 email 查询单条记录")
    public Result<SysUser> getByEmail(@RequestParam String email) {
        return Result.success(sysUserService.getByEmail(email));
    }

    /**
     * 根据 phone 查询单条记录。
     */
    @GetMapping("/get-by-phone")
    @Operation(summary = "根据 phone 查询单条记录")
    public Result<SysUser> getByPhone(@RequestParam String phone) {
        return Result.success(sysUserService.getByPhone(phone));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<SysUser>> listByStatus(@RequestParam Integer status) {
        return Result.success(sysUserService.listByStatus(status));
    }
}