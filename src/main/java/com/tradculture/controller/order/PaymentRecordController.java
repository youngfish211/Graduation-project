package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.PaymentRecord;
import com.tradculture.service.order.PaymentRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 支付流水，回调需验签与幂等 接口。
 */
@RestController
@RequestMapping("/api/order/payment-record")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 支付流水，回调需验签与幂等")
public class PaymentRecordController {

    private final PaymentRecordService paymentRecordService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<PaymentRecord>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) String paymentNo,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<PaymentRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, PaymentRecord::getStatus, status);
        wrapper.eq(orderId != null, PaymentRecord::getOrderId, orderId);
        wrapper.like(org.springframework.util.StringUtils.hasText(paymentNo), PaymentRecord::getPaymentNo, paymentNo);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(PaymentRecord::getPaymentNo, keyword));
        }
        wrapper.orderByDesc(PaymentRecord::getCreatedAt);
        return Result.success(PageResult.of(paymentRecordService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<PaymentRecord>> list() {
        return Result.success(paymentRecordService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<PaymentRecord> getById(@PathVariable Long id) {
        return Result.success(paymentRecordService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody PaymentRecord entity) {
        return paymentRecordService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody PaymentRecord entity) {
        return paymentRecordService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return paymentRecordService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 order_id 查询列表。
     */
    @GetMapping("/list-by-order-id")
    @Operation(summary = "根据 order_id 查询列表")
    public Result<List<PaymentRecord>> listByOrderId(@RequestParam Long orderId) {
        return Result.success(paymentRecordService.listByOrderId(orderId));
    }

    /**
     * 根据 payment_no 查询单条记录。
     */
    @GetMapping("/get-by-payment-no")
    @Operation(summary = "根据 payment_no 查询单条记录")
    public Result<PaymentRecord> getByPaymentNo(@RequestParam String paymentNo) {
        return Result.success(paymentRecordService.getByPaymentNo(paymentNo));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<PaymentRecord>> listByStatus(@RequestParam Integer status) {
        return Result.success(paymentRecordService.listByStatus(status));
    }
}