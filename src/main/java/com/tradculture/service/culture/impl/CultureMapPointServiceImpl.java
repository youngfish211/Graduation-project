package com.tradculture.service.culture.impl;

import com.tradculture.dao.culture.CultureMapPointDao;
import com.tradculture.entity.culture.CultureMapPoint;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.culture.CultureMapPointService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文化地图点位 业务服务实现。
 */
@Service
public class CultureMapPointServiceImpl extends BaseServiceImpl<CultureMapPointDao, CultureMapPoint> implements CultureMapPointService {

    @Override
    public List<CultureMapPoint> listByRegionId(Long regionId) {
        return baseDao.listByRegionId(regionId);
    }
}