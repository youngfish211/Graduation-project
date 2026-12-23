package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.ProductSku;
import com.tradculture.service.mall.ProductSkuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * SKU规格、价格和库存，可售库存=stock-locked_stock 接口。
 */
@RestController
@RequestMapping("/api/mall/product-sku")
@RequiredArgsConstructor
@Tag(name = "文创商城 - SKU规格、价格和库存，可售库存=stock-locked_stock")
public class ProductSkuController {

    private final ProductSkuService productSkuService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ProductSku>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) String skuCode,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ProductSku> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, ProductSku::getStatus, status);
        wrapper.eq(productId != null, ProductSku::getProductId, productId);
        wrapper.like(org.springframework.util.StringUtils.hasText(skuCode), ProductSku::getSkuCode, skuCode);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ProductSku::getSkuCode, keyword));
        }
        wrapper.orderByDesc(ProductSku::getCreatedAt);
        return Result.success(PageResult.of(productSkuService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ProductSku>> list() {
        return Result.success(productSkuService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ProductSku> getById(@PathVariable Long id) {
        return Result.success(productSkuService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ProductSku entity) {
        return productSkuService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ProductSku entity) {
        return productSkuService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productSkuService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 product_id 查询列表。
     */
    @GetMapping("/list-by-product-id")
    @Operation(summary = "根据 product_id 查询列表")
    public Result<List<ProductSku>> listByProductId(@RequestParam Long productId) {
        return Result.success(productSkuService.listByProductId(productId));
    }

    /**
     * 根据 sku_code 查询单条记录。
     */
    @GetMapping("/get-by-sku-code")
    @Operation(summary = "根据 sku_code 查询单条记录")
    public Result<ProductSku> getBySkuCode(@RequestParam String skuCode) {
        return Result.success(productSkuService.getBySkuCode(skuCode));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<ProductSku>> listByStatus(@RequestParam Integer status) {
        return Result.success(productSkuService.listByStatus(status));
    }
}