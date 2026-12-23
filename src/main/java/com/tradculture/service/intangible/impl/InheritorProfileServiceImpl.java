package com.tradculture.service.intangible.impl;

import com.tradculture.dao.intangible.InheritorProfileDao;
import com.tradculture.entity.intangible.InheritorProfile;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.intangible.InheritorProfileService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 传承人公开资料 业务服务实现。
 */
@Service
public class InheritorProfileServiceImpl extends BaseServiceImpl<InheritorProfileDao, InheritorProfile> implements InheritorProfileService {

    @Override
    public List<InheritorProfile> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}