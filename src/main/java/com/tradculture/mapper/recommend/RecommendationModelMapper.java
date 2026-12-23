package com.tradculture.mapper.recommend;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recommend.RecommendationModel;
import org.apache.ibatis.annotations.Mapper;

/**
 * 推荐算法版本、参数和上线记录 Mapper（IO接口）。
 */
@Mapper
public interface RecommendationModelMapper extends BaseMapper<RecommendationModel> {
}
