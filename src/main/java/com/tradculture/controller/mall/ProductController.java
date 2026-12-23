package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.Product;
import com.tradculture.service.mall.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品SPU主体 接口。
 */
@RestController
@RequestMapping("/api/mall/product")
@RequiredArgsConstructor
@Tag(name = "文创商城 - 商品SPU主体")
public class ProductController {

    private final ProductService productService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<Product>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long merchantId,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long originProjectId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, Product::getStatus, status);
        wrapper.eq(merchantId != null, Product::getMerchantId, merchantId);
        wrapper.eq(categoryId != null, Product::getCategoryId, categoryId);
        wrapper.eq(originProjectId != null, Product::getOriginProjectId, originProjectId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Product::getName, keyword));
        }
        wrapper.orderByDesc(Product::getCreatedAt);
        return Result.success(PageResult.of(productService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<Product>> list() {
        return Result.success(productService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<Product> getById(@PathVariable Long id) {
        return Result.success(productService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody Product entity) {
        return productService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody Product entity) {
        return productService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 merchant_id 查询列表。
     */
    @GetMapping("/list-by-merchant-id")
    @Operation(summary = "根据 merchant_id 查询列表")
    public Result<List<Product>> listByMerchantId(@RequestParam Long merchantId) {
        return Result.success(productService.listByMerchantId(merchantId));
    }

    /**
     * 根据 category_id 查询列表。
     */
    @GetMapping("/list-by-category-id")
    @Operation(summary = "根据 category_id 查询列表")
    public Result<List<Product>> listByCategoryId(@RequestParam Long categoryId) {
        return Result.success(productService.listByCategoryId(categoryId));
    }

    /**
     * 根据 origin_project_id 查询列表。
     */
    @GetMapping("/list-by-origin-project-id")
    @Operation(summary = "根据 origin_project_id 查询列表")
    public Result<List<Product>> listByOriginProjectId(@RequestParam Long originProjectId) {
        return Result.success(productService.listByOriginProjectId(originProjectId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<Product>> listByStatus(@RequestParam Integer status) {
        return Result.success(productService.listByStatus(status));
    }
}