package com.tradculture.mapper.event;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.event.CulturalEvent;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文化活动信息 Mapper（IO接口）。
 */
@Mapper
public interface CulturalEventMapper extends BaseMapper<CulturalEvent> {
}
