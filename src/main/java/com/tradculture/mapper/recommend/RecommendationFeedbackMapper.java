package com.tradculture.mapper.recommend;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recommend.RecommendationFeedback;
import org.apache.ibatis.annotations.Mapper;

/**
 * 推荐反馈，与曝光记录关联 Mapper（IO接口）。
 */
@Mapper
public interface RecommendationFeedbackMapper extends BaseMapper<RecommendationFeedback> {
}
