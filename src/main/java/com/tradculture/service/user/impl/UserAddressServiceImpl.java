package com.tradculture.service.user.impl;

import com.tradculture.dao.user.UserAddressDao;
import com.tradculture.entity.user.UserAddress;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.user.UserAddressService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 收货地址 业务服务实现。
 */
@Service
public class UserAddressServiceImpl extends BaseServiceImpl<UserAddressDao, UserAddress> implements UserAddressService {

    @Override
    public List<UserAddress> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}