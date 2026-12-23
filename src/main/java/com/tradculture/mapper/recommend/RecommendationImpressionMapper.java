package com.tradculture.mapper.recommend;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recommend.RecommendationImpression;
import org.apache.ibatis.annotations.Mapper;

/**
 * 推荐曝光明细 Mapper（IO接口）。
 */
@Mapper
public interface RecommendationImpressionMapper extends BaseMapper<RecommendationImpression> {
}
