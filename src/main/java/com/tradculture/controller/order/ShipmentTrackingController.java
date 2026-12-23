package com.tradculture.controller.order;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.order.ShipmentTracking;
import com.tradculture.service.order.ShipmentTrackingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 物流轨迹明细 接口。
 */
@RestController
@RequestMapping("/api/order/shipment-tracking")
@RequiredArgsConstructor
@Tag(name = "交易履约 - 物流轨迹明细")
public class ShipmentTrackingController {

    private final ShipmentTrackingService shipmentTrackingService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<ShipmentTracking>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long shipmentId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<ShipmentTracking> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(shipmentId != null, ShipmentTracking::getShipmentId, shipmentId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(ShipmentTracking::getTrackingStatus, keyword));
        }
        wrapper.orderByDesc(ShipmentTracking::getCreatedAt);
        return Result.success(PageResult.of(shipmentTrackingService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<ShipmentTracking>> list() {
        return Result.success(shipmentTrackingService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<ShipmentTracking> getById(@PathVariable Long id) {
        return Result.success(shipmentTrackingService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody ShipmentTracking entity) {
        return shipmentTrackingService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody ShipmentTracking entity) {
        return shipmentTrackingService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return shipmentTrackingService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 shipment_id 查询列表。
     */
    @GetMapping("/list-by-shipment-id")
    @Operation(summary = "根据 shipment_id 查询列表")
    public Result<List<ShipmentTracking>> listByShipmentId(@RequestParam Long shipmentId) {
        return Result.success(shipmentTrackingService.listByShipmentId(shipmentId));
    }
}