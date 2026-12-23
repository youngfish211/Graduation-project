package com.tradculture.mapper.recommend;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recommend.UserBehavior;
import org.apache.ibatis.annotations.Mapper;

/**
 * 行为事件明细，高频日志可按月分区或归档 Mapper（IO接口）。
 */
@Mapper
public interface UserBehaviorMapper extends BaseMapper<UserBehavior> {
}
