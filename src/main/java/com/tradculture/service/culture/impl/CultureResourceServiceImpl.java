package com.tradculture.service.culture.impl;

import com.tradculture.dao.culture.CultureResourceDao;
import com.tradculture.entity.culture.CultureResource;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.culture.CultureResourceService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文化目录内容主表 业务服务实现。
 */
@Service
public class CultureResourceServiceImpl extends BaseServiceImpl<CultureResourceDao, CultureResource> implements CultureResourceService {

    @Override
    public List<CultureResource> listByCategoryId(Long categoryId) {
        return baseDao.listByCategoryId(categoryId);
    }

    @Override
    public List<CultureResource> listByRegionId(Long regionId) {
        return baseDao.listByRegionId(regionId);
    }

    @Override
    public List<CultureResource> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}