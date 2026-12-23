package com.tradculture.service.marketing.impl;

import com.tradculture.dao.marketing.UserCouponDao;
import com.tradculture.entity.marketing.UserCoupon;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.marketing.UserCouponService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 用户领取优惠券实例 业务服务实现。
 */
@Service
public class UserCouponServiceImpl extends BaseServiceImpl<UserCouponDao, UserCoupon> implements UserCouponService {

    @Override
    public List<UserCoupon> listByCouponId(Long couponId) {
        return baseDao.listByCouponId(couponId);
    }

    @Override
    public List<UserCoupon> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<UserCoupon> listByUsedOrderId(Long usedOrderId) {
        return baseDao.listByUsedOrderId(usedOrderId);
    }
}