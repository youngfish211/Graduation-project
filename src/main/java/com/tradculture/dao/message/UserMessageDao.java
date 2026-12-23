package com.tradculture.dao.message;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.message.UserMessage;
import java.util.List;

/**
 * 站内消息收件箱 数据访问接口。
 */
public interface UserMessageDao extends BaseDao<UserMessage> {

    /**
     * 根据 user_id 查询列表。
     */
    List<UserMessage> listByUserId(Long userId);
}