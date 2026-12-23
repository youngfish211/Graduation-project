package com.tradculture.service.mall;

import com.tradculture.entity.mall.CartItem;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 购物车SKU条目，加入购物车不锁定库存 业务服务接口。
 */
public interface CartItemService extends BaseService<CartItem> {

    /**
     * 根据 cart_id 查询列表。
     */
    List<CartItem> listByCartId(Long cartId);

    /**
     * 根据 sku_id 查询列表。
     */
    List<CartItem> listBySkuId(Long skuId);
}