package com.tradculture.controller.mall;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.mall.ProductTagRelation;
import com.tradculture.service.mall.ProductTagRelationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品与标签多对多 接口。
 */
@RestController
@RequestMapping("/api/mall/product-tag-relation")
@RequiredArgsConstructor
@Tag(name = "文创商城 - 商品与标签多对多")
public class ProductTagRelationController {

    private final ProductTagRelationService productTagRelationService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ProductTagRelation>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) Long tagId) {
        LambdaQueryWrapper<ProductTagRelation> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(productId != null, ProductTagRelation::getProductId, productId);
        wrapper.eq(tagId != null, ProductTagRelation::getTagId, tagId);
        wrapper.orderByDesc(ProductTagRelation::getCreatedAt);
        return Result.success(PageResult.of(productTagRelationService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ProductTagRelation>> list() {
        return Result.success(productTagRelationService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ProductTagRelation> getById(@PathVariable Long id) {
        return Result.success(productTagRelationService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ProductTagRelation entity) {
        return productTagRelationService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ProductTagRelation entity) {
        return productTagRelationService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productTagRelationService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 product_id 查询列表。
     */
    @GetMapping("/list-by-product-id")
    @Operation(summary = "根据 product_id 查询列表")
    public Result<List<ProductTagRelation>> listByProductId(@RequestParam Long productId) {
        return Result.success(productTagRelationService.listByProductId(productId));
    }

    /**
     * 根据 tag_id 查询列表。
     */
    @GetMapping("/list-by-tag-id")
    @Operation(summary = "根据 tag_id 查询列表")
    public Result<List<ProductTagRelation>> listByTagId(@RequestParam Long tagId) {
        return Result.success(productTagRelationService.listByTagId(tagId));
    }
}