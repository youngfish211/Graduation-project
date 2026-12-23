package com.tradculture.mapper.expert;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.expert.ExpertApplication;
import org.apache.ibatis.annotations.Mapper;

/**
 * 专家申请记录 Mapper（IO接口）。
 */
@Mapper
public interface ExpertApplicationMapper extends BaseMapper<ExpertApplication> {
}
