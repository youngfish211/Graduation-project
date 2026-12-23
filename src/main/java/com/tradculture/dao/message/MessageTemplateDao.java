package com.tradculture.dao.message;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.message.MessageTemplate;
import java.util.List;

/**
 * 站内消息或订阅消息模板 数据访问接口。
 */
public interface MessageTemplateDao extends BaseDao<MessageTemplate> {

    /**
     * 根据 template_code 查询单条记录。
     */
    MessageTemplate getByTemplateCode(String templateCode);

    /**
     * 根据状态查询列表。
     */
    List<MessageTemplate> listByStatus(Integer status);
}