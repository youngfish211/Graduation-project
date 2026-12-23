package com.tradculture.service.mall;

import com.tradculture.entity.mall.Merchant;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 商家/匠人经营主体，资质审核独立于专家认证 业务服务接口。
 */
public interface MerchantService extends BaseService<Merchant> {

    /**
     * 根据 user_id 查询列表。
     */
    List<Merchant> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<Merchant> listByStatus(Integer status);
}