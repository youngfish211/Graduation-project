package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.ProductCategory;
import com.tradculture.service.mall.ProductCategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品多级分类 接口。
 */
@RestController
@RequestMapping("/api/mall/product-category")
@RequiredArgsConstructor
@Tag(name = "文创商城 - 商品多级分类")
public class ProductCategoryController {

    private final ProductCategoryService productCategoryService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ProductCategory>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long parentId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ProductCategory> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, ProductCategory::getStatus, status);
        wrapper.eq(parentId != null, ProductCategory::getParentId, parentId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ProductCategory::getName, keyword));
        }
        wrapper.orderByDesc(ProductCategory::getCreatedAt);
        return Result.success(PageResult.of(productCategoryService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ProductCategory>> list() {
        return Result.success(productCategoryService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ProductCategory> getById(@PathVariable Long id) {
        return Result.success(productCategoryService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ProductCategory entity) {
        return productCategoryService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ProductCategory entity) {
        return productCategoryService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productCategoryService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 parent_id 查询列表。
     */
    @GetMapping("/list-by-parent-id")
    @Operation(summary = "根据 parent_id 查询列表")
    public Result<List<ProductCategory>> listByParentId(@RequestParam Long parentId) {
        return Result.success(productCategoryService.listByParentId(parentId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<ProductCategory>> listByStatus(@RequestParam Integer status) {
        return Result.success(productCategoryService.listByStatus(status));
    }
}