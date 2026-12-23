package com.tradculture.controller.sys;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.sys.SysAuditLog;
import com.tradculture.service.sys.SysAuditLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 管理员及关键操作审计日志 接口。
 */
@RestController
@RequestMapping("/api/sys/sys-audit-log")
@RequiredArgsConstructor
@Tag(name = "系统管理 - 管理员及关键操作审计日志")
public class SysAuditLogController {

    private final SysAuditLogService sysAuditLogService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<SysAuditLog>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long operatorUserId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<SysAuditLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(operatorUserId != null, SysAuditLog::getOperatorUserId, operatorUserId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(SysAuditLog::getOperation, keyword));
        }
        wrapper.orderByDesc(SysAuditLog::getCreatedAt);
        return Result.success(PageResult.of(sysAuditLogService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<SysAuditLog>> list() {
        return Result.success(sysAuditLogService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<SysAuditLog> getById(@PathVariable Long id) {
        return Result.success(sysAuditLogService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody SysAuditLog entity) {
        return sysAuditLogService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody SysAuditLog entity) {
        return sysAuditLogService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return sysAuditLogService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 operator_user_id 查询列表。
     */
    @GetMapping("/list-by-operator-user-id")
    @Operation(summary = "根据 operator_user_id 查询列表")
    public Result<List<SysAuditLog>> listByOperatorUserId(@RequestParam Long operatorUserId) {
        return Result.success(sysAuditLogService.listByOperatorUserId(operatorUserId));
    }
}