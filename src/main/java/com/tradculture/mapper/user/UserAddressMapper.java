package com.tradculture.mapper.user;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.user.UserAddress;
import org.apache.ibatis.annotations.Mapper;

/**
 * 收货地址 Mapper（IO接口）。
 */
@Mapper
public interface UserAddressMapper extends BaseMapper<UserAddress> {
}
