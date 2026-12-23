package com.tradculture.dao.culture.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.culture.CultureMapPointDao;
import com.tradculture.entity.culture.CultureMapPoint;
import com.tradculture.mapper.culture.CultureMapPointMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文化地图点位 数据访问实现。
 */
@Repository
public class CultureMapPointDaoImpl extends BaseDaoImpl<CultureMapPointMapper, CultureMapPoint> implements CultureMapPointDao {

    /**
     * 根据 region_id 查询列表。
     */
    @Override
    public List<CultureMapPoint> listByRegionId(Long regionId) {
        return list(new LambdaQueryWrapper<CultureMapPoint>()
                            .eq(CultureMapPoint::getRegionId, regionId));
    }
}