package com.tradculture.dao.message.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.message.PushDeliveryLogDao;
import com.tradculture.entity.message.PushDeliveryLog;
import com.tradculture.mapper.message.PushDeliveryLogMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 推送尝试、渠道返回状态和失败原因 数据访问实现。
 */
@Repository
public class PushDeliveryLogDaoImpl extends BaseDaoImpl<PushDeliveryLogMapper, PushDeliveryLog> implements PushDeliveryLogDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<PushDeliveryLog> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<PushDeliveryLog>()
                            .eq(PushDeliveryLog::getUserId, userId));
    }

    /**
     * 根据 message_id 查询列表。
     */
    @Override
    public List<PushDeliveryLog> listByMessageId(Long messageId) {
        return list(new LambdaQueryWrapper<PushDeliveryLog>()
                            .eq(PushDeliveryLog::getMessageId, messageId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<PushDeliveryLog> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<PushDeliveryLog>()
                            .eq(PushDeliveryLog::getStatus, status));
    }
}