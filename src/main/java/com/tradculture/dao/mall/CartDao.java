package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.Cart;
import java.util.List;

/**
 * 用户购物车主表 数据访问接口。
 */
public interface CartDao extends BaseDao<Cart> {

    /**
     * 根据 user_id 查询列表。
     */
    List<Cart> listByUserId(Long userId);
}