package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.CartDao;
import com.tradculture.entity.mall.Cart;
import com.tradculture.mapper.mall.CartMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 用户购物车主表 数据访问实现。
 */
@Repository
public class CartDaoImpl extends BaseDaoImpl<CartMapper, Cart> implements CartDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<Cart> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<Cart>()
                            .eq(Cart::getUserId, userId));
    }
}