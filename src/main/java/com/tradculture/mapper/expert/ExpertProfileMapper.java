package com.tradculture.mapper.expert;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.expert.ExpertProfile;
import org.apache.ibatis.annotations.Mapper;

/**
 * 认证通过后的专家公开档案 Mapper（IO接口）。
 */
@Mapper
public interface ExpertProfileMapper extends BaseMapper<ExpertProfile> {
}
