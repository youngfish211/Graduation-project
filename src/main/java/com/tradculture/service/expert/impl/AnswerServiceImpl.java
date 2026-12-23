package com.tradculture.service.expert.impl;

import com.tradculture.dao.expert.AnswerDao;
import com.tradculture.entity.expert.Answer;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.expert.AnswerService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 问题回答 业务服务实现。
 */
@Service
public class AnswerServiceImpl extends BaseServiceImpl<AnswerDao, Answer> implements AnswerService {

    @Override
    public List<Answer> listByQuestionId(Long questionId) {
        return baseDao.listByQuestionId(questionId);
    }

    @Override
    public List<Answer> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<Answer> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}