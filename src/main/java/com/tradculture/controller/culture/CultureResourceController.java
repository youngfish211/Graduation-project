package com.tradculture.controller.culture;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.culture.CultureResource;
import com.tradculture.service.culture.CultureResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文化目录内容主表 接口。
 */
@RestController
@RequestMapping("/api/culture/culture-resource")
@RequiredArgsConstructor
@Tag(name = "文化目录 - 文化目录内容主表")
public class CultureResourceController {

    private final CultureResourceService cultureResourceService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CultureResource>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long regionId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<CultureResource> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, CultureResource::getStatus, status);
        wrapper.eq(categoryId != null, CultureResource::getCategoryId, categoryId);
        wrapper.eq(regionId != null, CultureResource::getRegionId, regionId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(CultureResource::getTitle, keyword));
        }
        wrapper.orderByDesc(CultureResource::getCreatedAt);
        return Result.success(PageResult.of(cultureResourceService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CultureResource>> list() {
        return Result.success(cultureResourceService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CultureResource> getById(@PathVariable Long id) {
        return Result.success(cultureResourceService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CultureResource entity) {
        return cultureResourceService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CultureResource entity) {
        return cultureResourceService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cultureResourceService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 category_id 查询列表。
     */
    @GetMapping("/list-by-category-id")
    @Operation(summary = "根据 category_id 查询列表")
    public Result<List<CultureResource>> listByCategoryId(@RequestParam Long categoryId) {
        return Result.success(cultureResourceService.listByCategoryId(categoryId));
    }

    /**
     * 根据 region_id 查询列表。
     */
    @GetMapping("/list-by-region-id")
    @Operation(summary = "根据 region_id 查询列表")
    public Result<List<CultureResource>> listByRegionId(@RequestParam Long regionId) {
        return Result.success(cultureResourceService.listByRegionId(regionId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<CultureResource>> listByStatus(@RequestParam Integer status) {
        return Result.success(cultureResourceService.listByStatus(status));
    }
}