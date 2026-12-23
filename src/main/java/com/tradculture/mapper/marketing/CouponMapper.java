package com.tradculture.mapper.marketing;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.marketing.Coupon;
import org.apache.ibatis.annotations.Mapper;

/**
 * 优惠券规则模板 Mapper（IO接口）。
 */
@Mapper
public interface CouponMapper extends BaseMapper<Coupon> {
}
