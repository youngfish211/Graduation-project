package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.Shipment;
import com.tradculture.service.order.ShipmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 物流主记录，支持一订单多物流单 接口。
 */
@RestController
@RequestMapping("/api/order/shipment")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 物流主记录，支持一订单多物流单")
public class ShipmentController {

    private final ShipmentService shipmentService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<Shipment>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Long orderId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<Shipment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(status != null, Shipment::getStatus, status);
        wrapper.eq(orderId != null, Shipment::getOrderId, orderId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(Shipment::getCarrier, keyword));
        }
        wrapper.orderByDesc(Shipment::getCreatedAt);
        return Result.success(PageResult.of(shipmentService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<Shipment>> list() {
        return Result.success(shipmentService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<Shipment> getById(@PathVariable Long id) {
        return Result.success(shipmentService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody Shipment entity) {
        return shipmentService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody Shipment entity) {
        return shipmentService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return shipmentService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 order_id 查询列表。
     */
    @GetMapping("/list-by-order-id")
    @Operation(summary = "根据 order_id 查询列表")
    public Result<List<Shipment>> listByOrderId(@RequestParam Long orderId) {
        return Result.success(shipmentService.listByOrderId(orderId));
    }

    /**
     * 根据状态查询列表。
     */
    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态查询列表")
    public Result<List<Shipment>> listByStatus(@RequestParam Integer status) {
        return Result.success(shipmentService.listByStatus(status));
    }
}