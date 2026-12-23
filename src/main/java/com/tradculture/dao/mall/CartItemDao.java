package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.CartItem;
import java.util.List;

/**
 * 购物车SKU条目，加入购物车不锁定库存 数据访问接口。
 */
public interface CartItemDao extends BaseDao<CartItem> {

    /**
     * 根据 cart_id 查询列表。
     */
    List<CartItem> listByCartId(Long cartId);

    /**
     * 根据 sku_id 查询列表。
     */
    List<CartItem> listBySkuId(Long skuId);
}