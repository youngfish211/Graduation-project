package com.tradculture.service.culture.impl;

import com.tradculture.dao.culture.CultureCategoryDao;
import com.tradculture.entity.culture.CultureCategory;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.culture.CultureCategoryService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文化树形分类 业务服务实现。
 */
@Service
public class CultureCategoryServiceImpl extends BaseServiceImpl<CultureCategoryDao, CultureCategory> implements CultureCategoryService {

    @Override
    public List<CultureCategory> listByParentId(Long parentId) {
        return baseDao.listByParentId(parentId);
    }

    @Override
    public CultureCategory getByCode(String code) {
        return baseDao.getByCode(code);
    }

    @Override
    public List<CultureCategory> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}