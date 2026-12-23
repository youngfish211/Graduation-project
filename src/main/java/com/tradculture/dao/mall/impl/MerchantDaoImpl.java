package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.MerchantDao;
import com.tradculture.entity.mall.Merchant;
import com.tradculture.mapper.mall.MerchantMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 商家/匠人经营主体，资质审核独立于专家认证 数据访问实现。
 */
@Repository
public class MerchantDaoImpl extends BaseDaoImpl<MerchantMapper, Merchant> implements MerchantDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<Merchant> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<Merchant>()
                            .eq(Merchant::getUserId, userId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<Merchant> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<Merchant>()
                            .eq(Merchant::getStatus, status));
    }
}