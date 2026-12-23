package com.tradculture.dao.message.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.message.UserMessageDao;
import com.tradculture.entity.message.UserMessage;
import com.tradculture.mapper.message.UserMessageMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 站内消息收件箱 数据访问实现。
 */
@Repository
public class UserMessageDaoImpl extends BaseDaoImpl<UserMessageMapper, UserMessage> implements UserMessageDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<UserMessage> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserMessage>()
                            .eq(UserMessage::getUserId, userId));
    }
}