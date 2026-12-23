package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.OrderItem;
import com.tradculture.service.order.OrderItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单商品快照，商品删除或改价后仍可还原成交内容 接口。
 */
@RestController
@RequestMapping("/api/order/order-item")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 订单商品快照，商品删除或改价后仍可还原成交内容")
public class OrderItemController {

    private final OrderItemService orderItemService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<OrderItem>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<OrderItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(orderId != null, OrderItem::getOrderId, orderId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(OrderItem::getProductName, keyword));
        }
        wrapper.orderByDesc(OrderItem::getCreatedAt);
        return Result.success(PageResult.of(orderItemService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<OrderItem>> list() {
        return Result.success(orderItemService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<OrderItem> getById(@PathVariable Long id) {
        return Result.success(orderItemService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody OrderItem entity) {
        return orderItemService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody OrderItem entity) {
        return orderItemService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return orderItemService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 order_id 查询列表。
     */
    @GetMapping("/list-by-order-id")
    @Operation(summary = "根据 order_id 查询列表")
    public Result<List<OrderItem>> listByOrderId(@RequestParam Long orderId) {
        return Result.success(orderItemService.listByOrderId(orderId));
    }
}