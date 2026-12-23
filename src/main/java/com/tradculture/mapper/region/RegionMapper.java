package com.tradculture.mapper.region;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.region.Region;
import org.apache.ibatis.annotations.Mapper;

/**
 * 省市区县或平台自定义区域 Mapper（IO接口）。
 */
@Mapper
public interface RegionMapper extends BaseMapper<Region> {
}
