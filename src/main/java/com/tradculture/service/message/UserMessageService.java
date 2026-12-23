package com.tradculture.service.message;

import com.tradculture.entity.message.UserMessage;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 站内消息收件箱 业务服务接口。
 */
public interface UserMessageService extends BaseService<UserMessage> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserMessage> listByUserId(Long userId);
}