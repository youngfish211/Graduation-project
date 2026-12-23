package com.tradculture.dao.user.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.user.UserAddressDao;
import com.tradculture.entity.user.UserAddress;
import com.tradculture.mapper.user.UserAddressMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 收货地址 数据访问实现。
 */
@Repository
public class UserAddressDaoImpl extends BaseDaoImpl<UserAddressMapper, UserAddress> implements UserAddressDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<UserAddress> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserAddress>()
                            .eq(UserAddress::getUserId, userId));
    }
}