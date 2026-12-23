package com.tradculture.service.region.impl;

import com.tradculture.dao.region.RegionDao;
import com.tradculture.entity.region.Region;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.region.RegionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 省市区县或平台自定义区域 业务服务实现。
 */
@Service
public class RegionServiceImpl extends BaseServiceImpl<RegionDao, Region> implements RegionService {

    @Override
    public List<Region> listByParentId(Long parentId) {
        return baseDao.listByParentId(parentId);
    }
}