package com.tradculture.service.message;

import com.tradculture.entity.message.PushDeliveryLog;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 推送尝试、渠道返回状态和失败原因 业务服务接口。
 */
public interface PushDeliveryLogService extends BaseService<PushDeliveryLog> {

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