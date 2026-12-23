package com.tradculture.service.message.impl;

import com.tradculture.dao.message.PushDeliveryLogDao;
import com.tradculture.entity.message.PushDeliveryLog;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.message.PushDeliveryLogService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 推送尝试、渠道返回状态和失败原因 业务服务实现。
 */
@Service
public class PushDeliveryLogServiceImpl extends BaseServiceImpl<PushDeliveryLogDao, PushDeliveryLog> implements PushDeliveryLogService {

    @Override
    public List<PushDeliveryLog> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<PushDeliveryLog> listByMessageId(Long messageId) {
        return baseDao.listByMessageId(messageId);
    }

    @Override
    public List<PushDeliveryLog> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}