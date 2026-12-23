package com.tradculture.mapper.event;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.event.EventRegistration;
import org.apache.ibatis.annotations.Mapper;

/**
 * 活动报名记录 Mapper（IO接口）。
 */
@Mapper
public interface EventRegistrationMapper extends BaseMapper<EventRegistration> {
}
