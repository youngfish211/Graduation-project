package com.tradculture.service.expert.impl;

import com.tradculture.dao.expert.QuestionDao;
import com.tradculture.entity.expert.Question;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.expert.QuestionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 专家交流问题 业务服务实现。
 */
@Service
public class QuestionServiceImpl extends BaseServiceImpl<QuestionDao, Question> implements QuestionService {

    @Override
    public List<Question> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<Question> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}