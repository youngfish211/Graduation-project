package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.ProductReview;
import com.tradculture.service.order.ProductReviewService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品评价，关联已完成订单明细 接口。
 */
@RestController
@RequestMapping("/api/order/product-review")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 商品评价，关联已完成订单明细")
public class ProductReviewController {

    private final ProductReviewService productReviewService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ProductReview>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long orderItemId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ProductReview> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, ProductReview::getStatus, status);
        wrapper.eq(orderItemId != null, ProductReview::getOrderItemId, orderItemId);
        wrapper.eq(userId != null, ProductReview::getUserId, userId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ProductReview::getContent, keyword));
        }
        wrapper.orderByDesc(ProductReview::getCreatedAt);
        return Result.success(PageResult.of(productReviewService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ProductReview>> list() {
        return Result.success(productReviewService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ProductReview> getById(@PathVariable Long id) {
        return Result.success(productReviewService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ProductReview entity) {
        return productReviewService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ProductReview entity) {
        return productReviewService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productReviewService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 order_item_id 查询列表。
     */
    @GetMapping("/list-by-order-item-id")
    @Operation(summary = "根据 order_item_id 查询列表")
    public Result<List<ProductReview>> listByOrderItemId(@RequestParam Long orderItemId) {
        return Result.success(productReviewService.listByOrderItemId(orderItemId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<ProductReview>> listByUserId(@RequestParam Long userId) {
        return Result.success(productReviewService.listByUserId(userId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<ProductReview>> listByStatus(@RequestParam Integer status) {
        return Result.success(productReviewService.listByStatus(status));
    }
}