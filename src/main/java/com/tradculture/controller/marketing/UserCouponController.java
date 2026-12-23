package com.tradculture.controller.marketing;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tradculture.common.PageResult;
import com.tradculture.common.Result;
import com.tradculture.entity.marketing.UserCoupon;
import com.tradculture.service.marketing.UserCouponService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户领取优惠券实例 接口。
 */
@RestController
@RequestMapping("/api/marketing/user-coupon")
@RequiredArgsConstructor
@Tag(name = "营销管理 - 用户领取优惠券实例")
public class UserCouponController {

    private final UserCouponService userCouponService;

    /**
     * 分页查询。
     */
    @GetMapping
    @Operation(summary = "分页查询")
    public Result<PageResult<UserCoupon>> page(
            @RequestParam(defaultValue = "1") long current,
            @RequestParam(defaultValue = "10") long size,
            @RequestParam(required = false) Long couponId,
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false) Long usedOrderId,
            @RequestParam(required = false) String keyword) {
        LambdaQueryWrapper<UserCoupon> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(couponId != null, UserCoupon::getCouponId, couponId);
        wrapper.eq(userId != null, UserCoupon::getUserId, userId);
        wrapper.eq(usedOrderId != null, UserCoupon::getUsedOrderId, usedOrderId);
        if (org.springframework.util.StringUtils.hasText(keyword)) {
            wrapper.and(w -> w.like(UserCoupon::getReceivedAt, keyword));
        }
        wrapper.orderByDesc(UserCoupon::getCreatedAt);
        return Result.success(PageResult.of(userCouponService.page(new Page<>(current, size), wrapper)));
    }

    /**
     * 查询全部。
     */
    @GetMapping("/list")
    @Operation(summary = "查询全部")
    public Result<List<UserCoupon>> list() {
        return Result.success(userCouponService.list());
    }

    /**
     * 根据 ID 查询。
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询")
    public Result<UserCoupon> getById(@PathVariable Long id) {
        return Result.success(userCouponService.getById(id));
    }

    /**
     * 新增。
     */
    @PostMapping
    @Operation(summary = "新增")
    public Result<Void> save(@RequestBody UserCoupon entity) {
        return userCouponService.save(entity) ? Result.success() : Result.fail("新增失败");
    }

    /**
     * 修改。
     */
    @PutMapping
    @Operation(summary = "修改")
    public Result<Void> update(@RequestBody UserCoupon entity) {
        return userCouponService.updateById(entity) ? Result.success() : Result.fail("修改失败");
    }

    /**
     * 删除。
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "删除")
    public Result<Void> delete(@PathVariable Long id) {
        return userCouponService.removeById(id) ? Result.success() : Result.fail("删除失败");
    }

    /**
     * 根据 coupon_id 查询列表。
     */
    @GetMapping("/list-by-coupon-id")
    @Operation(summary = "根据 coupon_id 查询列表")
    public Result<List<UserCoupon>> listByCouponId(@RequestParam Long couponId) {
        return Result.success(userCouponService.listByCouponId(couponId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @GetMapping("/list-by-user-id")
    @Operation(summary = "根据 user_id 查询列表")
    public Result<List<UserCoupon>> listByUserId(@RequestParam Long userId) {
        return Result.success(userCouponService.listByUserId(userId));
    }

    /**
     * 根据 used_order_id 查询列表。
     */
    @GetMapping("/list-by-used-order-id")
    @Operation(summary = "根据 used_order_id 查询列表")
    public Result<List<UserCoupon>> listByUsedOrderId(@RequestParam Long usedOrderId) {
        return Result.success(userCouponService.listByUsedOrderId(usedOrderId));
    }
}