package com.tradculture.controller.culture;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.culture.CultureCategory;
import com.tradculture.service.culture.CultureCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 文化树形分类 接口。
 */
@RestController
@RequestMapping("/api/culture/culture-category")
@RequiredArgsConstructor
@Tag(name = "文化目录 - 文化树形分类")
public class CultureCategoryController {

    private final CultureCategoryService cultureCategoryService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<CultureCategory>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long parentId,
            @RequestParam(required = false) String code,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<CultureCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, CultureCategory::getStatus, status);
        wrapper.eq(parentId != null, CultureCategory::getParentId, parentId);
        wrapper.like(org.springframework.util.StringUtils.hasText(code), CultureCategory::getCode, code);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(CultureCategory::getName, keyword));
        }
        wrapper.orderByDesc(CultureCategory::getCreatedAt);
        return Result.success(PageResult.of(cultureCategoryService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<CultureCategory>> list() {
        return Result.success(cultureCategoryService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<CultureCategory> getById(@PathVariable Long id) {
        return Result.success(cultureCategoryService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody CultureCategory entity) {
        return cultureCategoryService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody CultureCategory entity) {
        return cultureCategoryService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return cultureCategoryService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 parent_id 查询列表。
     */
    @GetMapping("/list-by-parent-id")
    @Operation(summary = "根据 parent_id 查询列表")
    public Result<List<CultureCategory>> listByParentId(@RequestParam Long parentId) {
        return Result.success(cultureCategoryService.listByParentId(parentId));
    }

    /**
     * 根据 code 查询单条记录。
     */
    @GetMapping("/get-by-code")
    @Operation(summary = "根据 code 查询单条记录")
    public Result<CultureCategory> getByCode(@RequestParam String code) {
        return Result.success(cultureCategoryService.getByCode(code));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<CultureCategory>> listByStatus(@RequestParam Integer status) {
        return Result.success(cultureCategoryService.listByStatus(status));
    }
}