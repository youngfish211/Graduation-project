package com.tradculture.service.message.impl;

import com.tradculture.dao.message.MessageTemplateDao;
import com.tradculture.entity.message.MessageTemplate;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.message.MessageTemplateService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 站内消息或订阅消息模板 业务服务实现。
 */
@Service
public class MessageTemplateServiceImpl extends BaseServiceImpl<MessageTemplateDao, MessageTemplate> implements MessageTemplateService {

    @Override
    public MessageTemplate getByTemplateCode(String templateCode) {
        return baseDao.getByTemplateCode(templateCode);
    }

    @Override
    public List<MessageTemplate> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}