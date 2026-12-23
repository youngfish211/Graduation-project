package com.tradculture.controller.marketing;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.marketing.PromotionProduct;
import com.tradculture.service.marketing.PromotionProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 活动适用商品 接口。
 */
@RestController
@RequestMapping("/api/marketing/promotion-product")
@RequiredArgsConstructor
@Tag(name = "营销管理 - 活动适用商品")
public class PromotionProductController {

    private final PromotionProductService promotionProductService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<PromotionProduct>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long promotionId,
            @RequestParam(required = false) Long productId) {
        LambdaQueryWrapper<PromotionProduct> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(promotionId != null, PromotionProduct::getPromotionId, promotionId);
        wrapper.eq(productId != null, PromotionProduct::getProductId, productId);
        wrapper.orderByDesc(PromotionProduct::getCreatedAt);
        return Result.success(PageResult.of(promotionProductService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<PromotionProduct>> list() {
        return Result.success(promotionProductService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<PromotionProduct> getById(@PathVariable Long id) {
        return Result.success(promotionProductService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody PromotionProduct entity) {
        return promotionProductService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody PromotionProduct entity) {
        return promotionProductService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return promotionProductService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 promotion_id 查询列表。
     */
    @GetMapping("/list-by-promotion-id")
    @Operation(summary = "根据 promotion_id 查询列表")
    public Result<List<PromotionProduct>> listByPromotionId(@RequestParam Long promotionId) {
        return Result.success(promotionProductService.listByPromotionId(promotionId));
    }

    /**
     * 根据 product_id 查询列表。
     */
    @GetMapping("/list-by-product-id")
    @Operation(summary = "根据 product_id 查询列表")
    public Result<List<PromotionProduct>> listByProductId(@RequestParam Long productId) {
        return Result.success(promotionProductService.listByProductId(productId));
    }
}