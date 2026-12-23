package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.OrderStatusLog;
import com.tradculture.service.order.OrderStatusLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单状态变化日志 接口。
 */
@RestController
@RequestMapping("/api/order/order-status-log")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 订单状态变化日志")
public class OrderStatusLogController {

    private final OrderStatusLogService orderStatusLogService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<OrderStatusLog>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) Long operatorId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<OrderStatusLog> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(orderId != null, OrderStatusLog::getOrderId, orderId);
        wrapper.eq(operatorId != null, OrderStatusLog::getOperatorId, operatorId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(OrderStatusLog::getRemark, keyword));
        }
        wrapper.orderByDesc(OrderStatusLog::getCreatedAt);
        return Result.success(PageResult.of(orderStatusLogService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<OrderStatusLog>> list() {
        return Result.success(orderStatusLogService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<OrderStatusLog> getById(@PathVariable Long id) {
        return Result.success(orderStatusLogService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody OrderStatusLog entity) {
        return orderStatusLogService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody OrderStatusLog entity) {
        return orderStatusLogService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return orderStatusLogService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 order_id 查询列表。
     */
    @GetMapping("/list-by-order-id")
    @Operation(summary = "根据 order_id 查询列表")
    public Result<List<OrderStatusLog>> listByOrderId(@RequestParam Long orderId) {
        return Result.success(orderStatusLogService.listByOrderId(orderId));
    }

    /**
     * 根据 operator_id 查询列表。
     */
    @GetMapping("/list-by-operator-id")
    @Operation(summary = "根据 operator_id 查询列表")
    public Result<List<OrderStatusLog>> listByOperatorId(@RequestParam Long operatorId) {
        return Result.success(orderStatusLogService.listByOperatorId(operatorId));
    }
}