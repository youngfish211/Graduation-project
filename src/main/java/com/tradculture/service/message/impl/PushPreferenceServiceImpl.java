package com.tradculture.service.message.impl;

import com.tradculture.dao.message.PushPreferenceDao;
import com.tradculture.entity.message.PushPreference;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.message.PushPreferenceService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 按商品/活动/文化资讯等类别管理推送偏好 业务服务实现。
 */
@Service
public class PushPreferenceServiceImpl extends BaseServiceImpl<PushPreferenceDao, PushPreference> implements PushPreferenceService {

    @Override
    public List<PushPreference> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}