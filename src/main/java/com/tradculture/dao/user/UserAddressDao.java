package com.tradculture.dao.user;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.user.UserAddress;
import java.util.List;

/**
 * 收货地址 数据访问接口。
 */
public interface UserAddressDao extends BaseDao<UserAddress> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserAddress> listByUserId(Long userId);
}