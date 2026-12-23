package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.ProductReviewMedia;
import com.tradculture.service.order.ProductReviewMediaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 评价图片附件 接口。
 */
@RestController
@RequestMapping("/api/order/product-review-media")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 评价图片附件")
public class ProductReviewMediaController {

    private final ProductReviewMediaService productReviewMediaService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ProductReviewMedia>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long reviewId,
            @RequestParam(required = false) Long fileId) {
        LambdaQueryWrapper<ProductReviewMedia> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(reviewId != null, ProductReviewMedia::getReviewId, reviewId);
        wrapper.eq(fileId != null, ProductReviewMedia::getFileId, fileId);
        wrapper.orderByDesc(ProductReviewMedia::getCreatedAt);
        return Result.success(PageResult.of(productReviewMediaService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ProductReviewMedia>> list() {
        return Result.success(productReviewMediaService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ProductReviewMedia> getById(@PathVariable Long id) {
        return Result.success(productReviewMediaService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ProductReviewMedia entity) {
        return productReviewMediaService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ProductReviewMedia entity) {
        return productReviewMediaService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return productReviewMediaService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 review_id 查询列表。
     */
    @GetMapping("/list-by-review-id")
    @Operation(summary = "根据 review_id 查询列表")
    public Result<List<ProductReviewMedia>> listByReviewId(@RequestParam Long reviewId) {
        return Result.success(productReviewMediaService.listByReviewId(reviewId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @GetMapping("/list-by-file-id")
    @Operation(summary = "根据 file_id 查询列表")
    public Result<List<ProductReviewMedia>> listByFileId(@RequestParam Long fileId) {
        return Result.success(productReviewMediaService.listByFileId(fileId));
    }
}