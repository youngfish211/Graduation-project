package com.tradculture.dao.culture;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.culture.CultureCategory;
import java.util.List;

/**
 * 文化树形分类 数据访问接口。
 */
public interface CultureCategoryDao extends BaseDao<CultureCategory> {

    /**
     * 根据 parent_id 查询列表。
     */
    List<CultureCategory> listByParentId(Long parentId);

    /**
     * 根据 code 查询单条记录。
     */
    CultureCategory getByCode(String code);

    /**
     * 根据状态查询列表。
     */
    List<CultureCategory> listByStatus(Integer status);
}