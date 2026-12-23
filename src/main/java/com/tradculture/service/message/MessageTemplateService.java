package com.tradculture.service.message;

import com.tradculture.entity.message.MessageTemplate;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 站内消息或订阅消息模板 业务服务接口。
 */
public interface MessageTemplateService extends BaseService<MessageTemplate> {

    /**
     * 根据 template_code 查询单条记录。
     */
    MessageTemplate getByTemplateCode(String templateCode);

    /**
     * 根据状态查询列表。
     */
    List<MessageTemplate> listByStatus(Integer status);
}