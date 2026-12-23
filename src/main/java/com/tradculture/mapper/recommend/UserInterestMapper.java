package com.tradculture.mapper.recommend;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recommend.UserInterest;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户兴趣权重 Mapper（IO接口）。
 */
@Mapper
public interface UserInterestMapper extends BaseMapper<UserInterest> {
}
