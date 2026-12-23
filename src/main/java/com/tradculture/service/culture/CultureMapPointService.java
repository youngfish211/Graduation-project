package com.tradculture.service.culture;

import com.tradculture.entity.culture.CultureMapPoint;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文化地图点位 业务服务接口。
 */
public interface CultureMapPointService extends BaseService<CultureMapPoint> {

    /**
     * 根据 region_id 查询列表。
     */
    List<CultureMapPoint> listByRegionId(Long regionId);
}