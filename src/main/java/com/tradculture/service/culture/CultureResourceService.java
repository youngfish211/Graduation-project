package com.tradculture.service.culture;

import com.tradculture.entity.culture.CultureResource;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文化目录内容主表 业务服务接口。
 */
public interface CultureResourceService extends BaseService<CultureResource> {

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