package com.tradculture.service.user;

import com.tradculture.entity.user.UserAddress;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 收货地址 业务服务接口。
 */
public interface UserAddressService extends BaseService<UserAddress> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserAddress> listByUserId(Long userId);
}