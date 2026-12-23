package com.tradculture.service.marketing.impl;

import com.tradculture.dao.marketing.CouponDao;
import com.tradculture.entity.marketing.Coupon;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.marketing.CouponService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 优惠券规则模板 业务服务实现。
 */
@Service
public class CouponServiceImpl extends BaseServiceImpl<CouponDao, Coupon> implements CouponService {

    @Override
    public List<Coupon> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}