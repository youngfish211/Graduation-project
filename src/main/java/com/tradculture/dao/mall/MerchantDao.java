package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.Merchant;
import java.util.List;

/**
 * 商家/匠人经营主体，资质审核独立于专家认证 数据访问接口。
 */
public interface MerchantDao extends BaseDao<Merchant> {

    /**
     * 根据 user_id 查询列表。
     */
    List<Merchant> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<Merchant> listByStatus(Integer status);
}