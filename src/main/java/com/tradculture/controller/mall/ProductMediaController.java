package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.ProductMedia;
import com.tradculture.service.mall.ProductMediaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品主图、详情图和视频 接口。
 */
@RestController
@RequestMapping("/api/mall/product-media")
@RequiredArgsConstructor
@Tag(name = "文创商城 - 商品主图、详情图和视频")
public class ProductMediaController {

    private final ProductMediaService productMediaService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ProductMedia>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) Long skuId,
            @RequestParam(required = false) Long fileId) {
        LambdaQueryWrapper<ProductMedia> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(productId != null, ProductMedia::getProductId, productId);
        wrapper.eq(skuId != null, ProductMedia::getSkuId, skuId);
        wrapper.eq(fileId != null, ProductMedia::getFileId, fileId);
        wrapper.orderByDesc(ProductMedia::getCreatedAt);
        return Result.success(PageResult.of(productMediaService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ProductMedia>> list() {
        return Result.success(productMediaService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ProductMedia> getById(@PathVariable Long id) {
        return Result.success(productMediaService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ProductMedia entity) {
        return productMediaService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ProductMedia entity) {
        return productMediaService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productMediaService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 product_id 查询列表。
     */
    @GetMapping("/list-by-product-id")
    @Operation(summary = "根据 product_id 查询列表")
    public Result<List<ProductMedia>> listByProductId(@RequestParam Long productId) {
        return Result.success(productMediaService.listByProductId(productId));
    }

    /**
     * 根据 sku_id 查询列表。
     */
    @GetMapping("/list-by-sku-id")
    @Operation(summary = "根据 sku_id 查询列表")
    public Result<List<ProductMedia>> listBySkuId(@RequestParam Long skuId) {
        return Result.success(productMediaService.listBySkuId(skuId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @GetMapping("/list-by-file-id")
    @Operation(summary = "根据 file_id 查询列表")
    public Result<List<ProductMedia>> listByFileId(@RequestParam Long fileId) {
        return Result.success(productMediaService.listByFileId(fileId));
    }
}