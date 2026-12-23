package com.tradculture.service.marketing;

import com.tradculture.entity.marketing.Coupon;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 优惠券规则模板 业务服务接口。
 */
public interface CouponService extends BaseService<Coupon> {

    /**
     * 根据状态查询列表。
     */
    List<Coupon> listByStatus(Integer status);
}