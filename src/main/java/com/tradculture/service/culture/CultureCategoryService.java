package com.tradculture.service.culture;

import com.tradculture.entity.culture.CultureCategory;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文化树形分类 业务服务接口。
 */
public interface CultureCategoryService extends BaseService<CultureCategory> {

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