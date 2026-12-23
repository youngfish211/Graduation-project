package com.tradculture.mapper.message;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.message.PushDeliveryLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 推送尝试、渠道返回状态和失败原因 Mapper（IO接口）。
 */
@Mapper
public interface PushDeliveryLogMapper extends BaseMapper<PushDeliveryLog> {
}
