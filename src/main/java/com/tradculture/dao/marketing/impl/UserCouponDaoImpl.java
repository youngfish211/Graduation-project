package com.tradculture.dao.marketing.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.marketing.UserCouponDao;
import com.tradculture.entity.marketing.UserCoupon;
import com.tradculture.mapper.marketing.UserCouponMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 用户领取优惠券实例 数据访问实现。
 */
@Repository
public class UserCouponDaoImpl extends BaseDaoImpl<UserCouponMapper, UserCoupon> implements UserCouponDao {

    /**
     * 根据 coupon_id 查询列表。
     */
    @Override
    public List<UserCoupon> listByCouponId(Long couponId) {
        return list(new LambdaQueryWrapper<UserCoupon>()
                            .eq(UserCoupon::getCouponId, couponId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<UserCoupon> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserCoupon>()
                            .eq(UserCoupon::getUserId, userId));
    }

    /**
     * 根据 used_order_id 查询列表。
     */
    @Override
    public List<UserCoupon> listByUsedOrderId(Long usedOrderId) {
        return list(new LambdaQueryWrapper<UserCoupon>()
                            .eq(UserCoupon::getUsedOrderId, usedOrderId));
    }
}