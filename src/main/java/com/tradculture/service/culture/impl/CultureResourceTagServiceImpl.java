package com.tradculture.service.culture.impl;

import com.tradculture.dao.culture.CultureResourceTagDao;
import com.tradculture.entity.culture.CultureResourceTag;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.culture.CultureResourceTagService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文化资源与标签多对多 业务服务实现。
 */
@Service
public class CultureResourceTagServiceImpl extends BaseServiceImpl<CultureResourceTagDao, CultureResourceTag> implements CultureResourceTagService {

    @Override
    public List<CultureResourceTag> listByResourceId(Long resourceId) {
        return baseDao.listByResourceId(resourceId);
    }

    @Override
    public List<CultureResourceTag> listByTagId(Long tagId) {
        return baseDao.listByTagId(tagId);
    }
}