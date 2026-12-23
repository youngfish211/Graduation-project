package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.CartItemDao;
import com.tradculture.entity.mall.CartItem;
import com.tradculture.mapper.mall.CartItemMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 购物车SKU条目，加入购物车不锁定库存 数据访问实现。
 */
@Repository
public class CartItemDaoImpl extends BaseDaoImpl<CartItemMapper, CartItem> implements CartItemDao {

    /**
     * 根据 cart_id 查询列表。
     */
    @Override
    public List<CartItem> listByCartId(Long cartId) {
        return list(new LambdaQueryWrapper<CartItem>()
                            .eq(CartItem::getCartId, cartId));
    }

    /**
     * 根据 sku_id 查询列表。
     */
    @Override
    public List<CartItem> listBySkuId(Long skuId) {
        return list(new LambdaQueryWrapper<CartItem>()
                            .eq(CartItem::getSkuId, skuId));
    }
}