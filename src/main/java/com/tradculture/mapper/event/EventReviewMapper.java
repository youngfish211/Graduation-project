package com.tradculture.mapper.event;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.event.EventReview;
import org.apache.ibatis.annotations.Mapper;

/**
 * 活动评价 Mapper（IO接口）。
 */
@Mapper
public interface EventReviewMapper extends BaseMapper<EventReview> {
}
