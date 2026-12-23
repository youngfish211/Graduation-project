package com.tradculture.dao.marketing;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.marketing.Coupon;
import java.util.List;

/**
 * 优惠券规则模板 数据访问接口。
 */
public interface CouponDao extends BaseDao<Coupon> {

    /**
     * 根据状态查询列表。
     */
    List<Coupon> listByStatus(Integer status);
}