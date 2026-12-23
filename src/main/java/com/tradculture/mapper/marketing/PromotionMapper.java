package com.tradculture.mapper.marketing;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.marketing.Promotion;
import org.apache.ibatis.annotations.Mapper;

/**
 * 限时折扣、满减等活动规则 Mapper（IO接口）。
 */
@Mapper
public interface PromotionMapper extends BaseMapper<Promotion> {
}
