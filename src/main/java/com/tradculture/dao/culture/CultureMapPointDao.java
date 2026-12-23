package com.tradculture.dao.culture;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.culture.CultureMapPoint;
import java.util.List;

/**
 * 文化地图点位 数据访问接口。
 */
public interface CultureMapPointDao extends BaseDao<CultureMapPoint> {

    /**
     * 根据 region_id 查询列表。
     */
    List<CultureMapPoint> listByRegionId(Long regionId);
}