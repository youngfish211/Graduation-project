package com.tradculture.dao.message.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.message.MessageTemplateDao;
import com.tradculture.entity.message.MessageTemplate;
import com.tradculture.mapper.message.MessageTemplateMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 站内消息或订阅消息模板 数据访问实现。
 */
@Repository
public class MessageTemplateDaoImpl extends BaseDaoImpl<MessageTemplateMapper, MessageTemplate> implements MessageTemplateDao {

    /**
     * 根据 template_code 查询单条记录。
     */
    @Override
    public MessageTemplate getByTemplateCode(String templateCode) {
        return getOne(new LambdaQueryWrapper<MessageTemplate>()
                            .eq(MessageTemplate::getTemplateCode, templateCode), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<MessageTemplate> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<MessageTemplate>()
                            .eq(MessageTemplate::getStatus, status));
    }
}