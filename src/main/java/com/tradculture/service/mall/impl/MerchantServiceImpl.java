package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.MerchantDao;
import com.tradculture.entity.mall.Merchant;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.MerchantService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 商家/匠人经营主体，资质审核独立于专家认证 业务服务实现。
 */
@Service
public class MerchantServiceImpl extends BaseServiceImpl<MerchantDao, Merchant> implements MerchantService {

    @Override
    public List<Merchant> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<Merchant> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}