package com.tradculture.controller.region;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.region.Region;
import com.tradculture.service.region.RegionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 省市区县或平台自定义区域 接口。
 */
@RestController
@RequestMapping("/api/region/region")
@RequiredArgsConstructor
@Tag(name = "区域管理 - 省市区县或平台自定义区域")
public class RegionController {

    private final RegionService regionService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<Region>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long parentId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<Region> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(parentId != null, Region::getParentId, parentId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Region::getRegionCode, keyword));
        }
        wrapper.orderByDesc(Region::getCreatedAt);
        return Result.success(PageResult.of(regionService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<Region>> list() {
        return Result.success(regionService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<Region> getById(@PathVariable Long id) {
        return Result.success(regionService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody Region entity) {
        return regionService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody Region entity) {
        return regionService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return regionService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 parent_id 查询列表。
     */
    @GetMapping("/list-by-parent-id")
    @Operation(summary = "根据 parent_id 查询列表")
    public Result<List<Region>> listByParentId(@RequestParam Long parentId) {
        return Result.success(regionService.listByParentId(parentId));
    }
}