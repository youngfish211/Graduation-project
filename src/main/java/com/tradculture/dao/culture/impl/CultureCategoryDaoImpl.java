package com.tradculture.dao.culture.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.culture.CultureCategoryDao;
import com.tradculture.entity.culture.CultureCategory;
import com.tradculture.mapper.culture.CultureCategoryMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文化树形分类 数据访问实现。
 */
@Repository
public class CultureCategoryDaoImpl extends BaseDaoImpl<CultureCategoryMapper, CultureCategory> implements CultureCategoryDao {

    /**
     * 根据 parent_id 查询列表。
     */
    @Override
    public List<CultureCategory> listByParentId(Long parentId) {
        return list(new LambdaQueryWrapper<CultureCategory>()
                            .eq(CultureCategory::getParentId, parentId));
    }

    /**
     * 根据 code 查询单条记录。
     */
    @Override
    public CultureCategory getByCode(String code) {
        return getOne(new LambdaQueryWrapper<CultureCategory>()
                            .eq(CultureCategory::getCode, code), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<CultureCategory> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<CultureCategory>()
                            .eq(CultureCategory::getStatus, status));
    }
}