package com.tradculture.dao.marketing.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.marketing.CouponDao;
import com.tradculture.entity.marketing.Coupon;
import com.tradculture.mapper.marketing.CouponMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 优惠券规则模板 数据访问实现。
 */
@Repository
public class CouponDaoImpl extends BaseDaoImpl<CouponMapper, Coupon> implements CouponDao {

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<Coupon> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<Coupon>()
                            .eq(Coupon::getStatus, status));
    }
}