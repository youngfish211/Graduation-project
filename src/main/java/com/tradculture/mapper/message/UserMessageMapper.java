package com.tradculture.mapper.message;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.message.UserMessage;
import org.apache.ibatis.annotations.Mapper;

/**
 * 站内消息收件箱 Mapper（IO接口）。
 */
@Mapper
public interface UserMessageMapper extends BaseMapper<UserMessage> {
}
