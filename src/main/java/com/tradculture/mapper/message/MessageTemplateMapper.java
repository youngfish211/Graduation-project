package com.tradculture.mapper.message;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.message.MessageTemplate;
import org.apache.ibatis.annotations.Mapper;

/**
 * 站内消息或订阅消息模板 Mapper（IO接口）。
 */
@Mapper
public interface MessageTemplateMapper extends BaseMapper<MessageTemplate> {
}
