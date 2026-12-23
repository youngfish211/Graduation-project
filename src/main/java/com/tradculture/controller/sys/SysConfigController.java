package com.tradculture.controller.sys;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.sys.SysConfig;
import com.tradculture.service.sys.SysConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 系统配置表 接口。
 */
@RestController
@RequestMapping("/api/sys/sys-config")
@RequiredArgsConstructor
@Tag(name = "系统管理 - 系统配置表")
public class SysConfigController {

    private final SysConfigService sysConfigService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<SysConfig>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) String configKey,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<SysConfig> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, SysConfig::getStatus, status);
        wrapper.like(org.springframework.util.StringUtils.hasText(configKey), SysConfig::getConfigKey, configKey);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(SysConfig::getConfigKey, keyword));
        }
        wrapper.orderByDesc(SysConfig::getCreatedAt);
        return Result.success(PageResult.of(sysConfigService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<SysConfig>> list() {
        return Result.success(sysConfigService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<SysConfig> getById(@PathVariable Long id) {
        return Result.success(sysConfigService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody SysConfig entity) {
        return sysConfigService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody SysConfig entity) {
        return sysConfigService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return sysConfigService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 config_key 查询单条记录。
     */
    @GetMapping("/get-by-config-key")
    @Operation(summary = "根据 config_key 查询单条记录")
    public Result<SysConfig> getByConfigKey(@RequestParam String configKey) {
        return Result.success(sysConfigService.getByConfigKey(configKey));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<SysConfig>> listByStatus(@RequestParam Integer status) {
        return Result.success(sysConfigService.listByStatus(status));
    }
}