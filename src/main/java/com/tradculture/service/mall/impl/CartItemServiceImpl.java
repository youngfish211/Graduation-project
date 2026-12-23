package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.CartItemDao;
import com.tradculture.entity.mall.CartItem;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.CartItemService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 购物车SKU条目，加入购物车不锁定库存 业务服务实现。
 */
@Service
public class CartItemServiceImpl extends BaseServiceImpl<CartItemDao, CartItem> implements CartItemService {

    @Override
    public List<CartItem> listByCartId(Long cartId) {
        return baseDao.listByCartId(cartId);
    }

    @Override
    public List<CartItem> listBySkuId(Long skuId) {
        return baseDao.listBySkuId(skuId);
    }
}