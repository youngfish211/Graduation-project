package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.CartDao;
import com.tradculture.entity.mall.Cart;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.CartService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 用户购物车主表 业务服务实现。
 */
@Service
public class CartServiceImpl extends BaseServiceImpl<CartDao, Cart> implements CartService {

    @Override
    public List<Cart> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}