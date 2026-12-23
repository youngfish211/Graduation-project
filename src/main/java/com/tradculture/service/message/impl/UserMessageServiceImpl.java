package com.tradculture.service.message.impl;

import com.tradculture.dao.message.UserMessageDao;
import com.tradculture.entity.message.UserMessage;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.message.UserMessageService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 站内消息收件箱 业务服务实现。
 */
@Service
public class UserMessageServiceImpl extends BaseServiceImpl<UserMessageDao, UserMessage> implements UserMessageService {

    @Override
    public List<UserMessage> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }
}