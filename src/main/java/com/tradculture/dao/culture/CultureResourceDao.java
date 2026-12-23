package com.tradculture.dao.culture;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.culture.CultureResource;
import java.util.List;

/**
 * 文化目录内容主表 数据访问接口。
 */
public interface CultureResourceDao extends BaseDao<CultureResource> {

    /**
     * 根据 category_id 查询列表。
     */
    List<CultureResource> listByCategoryId(Long categoryId);

    /**
     * 根据 region_id 查询列表。
     */
    List<CultureResource> listByRegionId(Long regionId);

    /**
     * 根据状态查询列表。
     */
    List<CultureResource> listByStatus(Integer status);
}