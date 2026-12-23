package com.tradculture.dao.culture.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.culture.CultureResourceDao;
import com.tradculture.entity.culture.CultureResource;
import com.tradculture.mapper.culture.CultureResourceMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文化目录内容主表 数据访问实现。
 */
@Repository
public class CultureResourceDaoImpl extends BaseDaoImpl<CultureResourceMapper, CultureResource> implements CultureResourceDao {

    /**
     * 根据 category_id 查询列表。
     */
    @Override
    public List<CultureResource> listByCategoryId(Long categoryId) {
        return list(new LambdaQueryWrapper<CultureResource>()
                            .eq(CultureResource::getCategoryId, categoryId));
    }

    /**
     * 根据 region_id 查询列表。
     */
    @Override
    public List<CultureResource> listByRegionId(Long regionId) {
        return list(new LambdaQueryWrapper<CultureResource>()
                            .eq(CultureResource::getRegionId, regionId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<CultureResource> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<CultureResource>()
                            .eq(CultureResource::getStatus, status));
    }
}