package com.tradculture.dao.message;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.message.PushDeliveryLog;
import java.util.List;

/**
 * 推送尝试、渠道返回状态和失败原因 数据访问接口。
 */
public interface PushDeliveryLogDao extends BaseDao<PushDeliveryLog> {

    /**
     * 根据 user_id 查询列表。
     */
    List<PushDeliveryLog> listByUserId(Long userId);

    /**
     * 根据 message_id 查询列表。
     */
    List<PushDeliveryLog> listByMessageId(Long messageId);

    /**
     * 根据状态查询列表。
     */
    List<PushDeliveryLog> listByStatus(Integer status);
}