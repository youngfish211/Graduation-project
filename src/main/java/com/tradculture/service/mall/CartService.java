package com.tradculture.service.mall;

import com.tradculture.entity.mall.Cart;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 用户购物车主表 业务服务接口。
 */
public interface CartService extends BaseService<Cart> {

    /**
     * 根据 user_id 查询列表。
     */
    List<Cart> listByUserId(Long userId);
}