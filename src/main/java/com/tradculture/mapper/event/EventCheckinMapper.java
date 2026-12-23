package com.tradculture.mapper.event;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.event.EventCheckin;
import org.apache.ibatis.annotations.Mapper;

/**
 * 签到记录，二维码应使用一次性或限时凭证 Mapper（IO接口）。
 */
@Mapper
public interface EventCheckinMapper extends BaseMapper<EventCheckin> {
}
