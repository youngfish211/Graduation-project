package com.tradculture.dao.marketing;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.marketing.UserCoupon;
import java.util.List;

/**
 * 用户领取优惠券实例 数据访问接口。
 */
public interface UserCouponDao extends BaseDao<UserCoupon> {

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