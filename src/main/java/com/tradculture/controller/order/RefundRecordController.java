package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.RefundRecord;
import com.tradculture.service.order.RefundRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 退款申请和退款结果 接口。
 */
@RestController
@RequestMapping("/api/order/refund-record")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 退款申请和退款结果")
public class RefundRecordController {

    private final RefundRecordService refundRecordService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<RefundRecord>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) Long paymentId,
            @RequestParam(required = false) Long reviewerId,
            @RequestParam(required = false) String refundNo,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<RefundRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, RefundRecord::getStatus, status);
        wrapper.eq(orderId != null, RefundRecord::getOrderId, orderId);
        wrapper.eq(paymentId != null, RefundRecord::getPaymentId, paymentId);
        wrapper.eq(reviewerId != null, RefundRecord::getReviewerId, reviewerId);
        wrapper.like(org.springframework.util.StringUtils.hasText(refundNo), RefundRecord::getRefundNo, refundNo);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(RefundRecord::getRefundNo, keyword));
        }
        wrapper.orderByDesc(RefundRecord::getCreatedAt);
        return Result.success(PageResult.of(refundRecordService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<RefundRecord>> list() {
        return Result.success(refundRecordService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<RefundRecord> getById(@PathVariable Long id) {
        return Result.success(refundRecordService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody RefundRecord entity) {
        return refundRecordService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody RefundRecord entity) {
        return refundRecordService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return refundRecordService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 order_id 查询列表。
     */
    @GetMapping("/list-by-order-id")
    @Operation(summary = "根据 order_id 查询列表")
    public Result<List<RefundRecord>> listByOrderId(@RequestParam Long orderId) {
        return Result.success(refundRecordService.listByOrderId(orderId));
    }

    /**
     * 根据 payment_id 查询列表。
     */
    @GetMapping("/list-by-payment-id")
    @Operation(summary = "根据 payment_id 查询列表")
    public Result<List<RefundRecord>> listByPaymentId(@RequestParam Long paymentId) {
        return Result.success(refundRecordService.listByPaymentId(paymentId));
    }

    /**
     * 根据 reviewer_id 查询列表。
     */
    @GetMapping("/list-by-reviewer-id")
    @Operation(summary = "根据 reviewer_id 查询列表")
    public Result<List<RefundRecord>> listByReviewerId(@RequestParam Long reviewerId) {
        return Result.success(refundRecordService.listByReviewerId(reviewerId));
    }

    /**
     * 根据 refund_no 查询单条记录。
     */
    @GetMapping("/get-by-refund-no")
    @Operation(summary = "根据 refund_no 查询单条记录")
    public Result<RefundRecord> getByRefundNo(@RequestParam String refundNo) {
        return Result.success(refundRecordService.getByRefundNo(refundNo));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<RefundRecord>> listByStatus(@RequestParam Integer status) {
        return Result.success(refundRecordService.listByStatus(status));
    }
}