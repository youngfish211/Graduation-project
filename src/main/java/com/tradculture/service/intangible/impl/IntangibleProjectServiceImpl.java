package com.tradculture.service.intangible.impl;

import com.tradculture.dao.intangible.IntangibleProjectDao;
import com.tradculture.entity.intangible.IntangibleProject;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.intangible.IntangibleProjectService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 非遗项目主体信息 业务服务实现。
 */
@Service
public class IntangibleProjectServiceImpl extends BaseServiceImpl<IntangibleProjectDao, IntangibleProject> implements IntangibleProjectService {

    @Override
    public List<IntangibleProject> listByCategoryId(Long categoryId) {
        return baseDao.listByCategoryId(categoryId);
    }

    @Override
    public List<IntangibleProject> listByRegionId(Long regionId) {
        return baseDao.listByRegionId(regionId);
    }

    @Override
    public List<IntangibleProject> listByCoverFileId(Long coverFileId) {
        return baseDao.listByCoverFileId(coverFileId);
    }

    @Override
    public List<IntangibleProject> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}