package com.tradculture.service.region;

import com.tradculture.entity.region.Region;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 省市区县或平台自定义区域 业务服务接口。
 */
public interface RegionService extends BaseService<Region> {

    /**
     * 根据 parent_id 查询列表。
     */
    List<Region> listByParentId(Long parentId);
}