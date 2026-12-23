package com.tradculture.mapper.marketing;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.marketing.UserCoupon;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户领取优惠券实例 Mapper（IO接口）。
 */
@Mapper
public interface UserCouponMapper extends BaseMapper<UserCoupon> {
}
