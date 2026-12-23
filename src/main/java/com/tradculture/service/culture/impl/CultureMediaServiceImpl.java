package com.tradculture.service.culture.impl;

import com.tradculture.dao.culture.CultureMediaDao;
import com.tradculture.entity.culture.CultureMedia;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.culture.CultureMediaService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文化条目媒体附件 业务服务实现。
 */
@Service
public class CultureMediaServiceImpl extends BaseServiceImpl<CultureMediaDao, CultureMedia> implements CultureMediaService {

    @Override
    public List<CultureMedia> listByResourceId(Long resourceId) {
        return baseDao.listByResourceId(resourceId);
    }

    @Override
    public List<CultureMedia> listByFileId(Long fileId) {
        return baseDao.listByFileId(fileId);
    }
}