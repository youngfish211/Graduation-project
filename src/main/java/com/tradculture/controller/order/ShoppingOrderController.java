package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.ShoppingOrder;
import com.tradculture.service.order.ShoppingOrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单主表，地址和金额为下单快照 接口。
 */
@RestController
@RequestMapping("/api/order/shopping-order")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 订单主表，地址和金额为下单快照")
public class ShoppingOrderController {

    private final ShoppingOrderService shoppingOrderService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ShoppingOrder>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) String orderNo,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ShoppingOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(userId != null, ShoppingOrder::getUserId, userId);
        wrapper.like(org.springframework.util.StringUtils.hasText(orderNo), ShoppingOrder::getOrderNo, orderNo);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ShoppingOrder::getOrderNo, keyword));
        }
        wrapper.orderByDesc(ShoppingOrder::getCreatedAt);
        return Result.success(PageResult.of(shoppingOrderService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ShoppingOrder>> list() {
        return Result.success(shoppingOrderService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ShoppingOrder> getById(@PathVariable Long id) {
        return Result.success(shoppingOrderService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ShoppingOrder entity) {
        return shoppingOrderService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ShoppingOrder entity) {
        return shoppingOrderService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return shoppingOrderService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<ShoppingOrder>> listByUserId(@RequestParam Long userId) {
        return Result.success(shoppingOrderService.listByUserId(userId));
    }

    /**
     * 根据 order_no 查询单条记录。
     */
    @GetMapping("/get-by-order-no")
    @Operation(summary = "根据 order_no 查询单条记录")
    public Result<ShoppingOrder> getByOrderNo(@RequestParam String orderNo) {
        return Result.success(shoppingOrderService.getByOrderNo(orderNo));
    }
}