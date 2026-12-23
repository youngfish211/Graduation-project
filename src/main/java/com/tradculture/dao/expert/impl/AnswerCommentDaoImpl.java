package com.tradculture.dao.expert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.expert.AnswerCommentDao;
import com.tradculture.entity.expert.AnswerComment;
import com.tradculture.mapper.expert.AnswerCommentMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 回答下的评论/回复 数据访问实现。
 */
@Repository
public class AnswerCommentDaoImpl extends BaseDaoImpl<AnswerCommentMapper, AnswerComment> implements AnswerCommentDao {

    /**
     * 根据 answer_id 查询列表。
     */
    @Override
    public List<AnswerComment> listByAnswerId(Long answerId) {
        return list(new LambdaQueryWrapper<AnswerComment>()
                            .eq(AnswerComment::getAnswerId, answerId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<AnswerComment> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<AnswerComment>()
                            .eq(AnswerComment::getUserId, userId));
    }

    /**
     * 根据 parent_id 查询列表。
     */
    @Override
    public List<AnswerComment> listByParentId(Long parentId) {
        return list(new LambdaQueryWrapper<AnswerComment>()
                            .eq(AnswerComment::getParentId, parentId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<AnswerComment> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<AnswerComment>()
                            .eq(AnswerComment::getStatus, status));
    }
}