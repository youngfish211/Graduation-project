package com.tradculture.dao.expert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.expert.AnswerDao;
import com.tradculture.entity.expert.Answer;
import com.tradculture.mapper.expert.AnswerMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 问题回答 数据访问实现。
 */
@Repository
public class AnswerDaoImpl extends BaseDaoImpl<AnswerMapper, Answer> implements AnswerDao {

    /**
     * 根据 question_id 查询列表。
     */
    @Override
    public List<Answer> listByQuestionId(Long questionId) {
        return list(new LambdaQueryWrapper<Answer>()
                            .eq(Answer::getQuestionId, questionId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<Answer> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<Answer>()
                            .eq(Answer::getUserId, userId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<Answer> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<Answer>()
                            .eq(Answer::getStatus, status));
    }
}