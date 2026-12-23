package com.tradculture.dao.region.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.region.RegionDao;
import com.tradculture.entity.region.Region;
import com.tradculture.mapper.region.RegionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 省市区县或平台自定义区域 数据访问实现。
 */
@Repository
public class RegionDaoImpl extends BaseDaoImpl<RegionMapper, Region> implements RegionDao {

    /**
     * 根据 parent_id 查询列表。
     */
    @Override
    public List<Region> listByParentId(Long parentId) {
        return list(new LambdaQueryWrapper<Region>()
                            .eq(Region::getParentId, parentId));
    }
}