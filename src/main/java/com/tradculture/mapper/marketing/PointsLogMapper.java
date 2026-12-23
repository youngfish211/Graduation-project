package com.tradculture.mapper.marketing;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.marketing.PointsLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 积分变动流水，余额可由流水核对 Mapper（IO接口）。
 */
@Mapper
public interface PointsLogMapper extends BaseMapper<PointsLog> {
}
