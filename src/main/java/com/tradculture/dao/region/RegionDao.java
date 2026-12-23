package com.tradculture.dao.region;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.region.Region;
import java.util.List;

/**
 * 省市区县或平台自定义区域 数据访问接口。
 */
public interface RegionDao extends BaseDao<Region> {

    /**
     * 根据 parent_id 查询列表。
     */
    List<Region> listByParentId(Long parentId);
}