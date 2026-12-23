package com.tradculture.service.marketing;

import com.tradculture.entity.marketing.UserCoupon;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 用户领取优惠券实例 业务服务接口。
 */
public interface UserCouponService extends BaseService<UserCoupon> {

    /**
     * 根据 coupon_id 查询列表。
     */
    List<UserCoupon> listByCouponId(Long couponId);

    /**
     * 根据 user_id 查询列表。
     */
    List<UserCoupon> listByUserId(Long userId);

    /**
     * 根据 used_order_id 查询列表。
     */
    List<UserCoupon> listByUsedOrderId(Long usedOrderId);
}