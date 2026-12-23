package com.tradculture.service.expert.impl;

import com.tradculture.dao.expert.AnswerCommentDao;
import com.tradculture.entity.expert.AnswerComment;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.expert.AnswerCommentService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 回答下的评论/回复 业务服务实现。
 */
@Service
public class AnswerCommentServiceImpl extends BaseServiceImpl<AnswerCommentDao, AnswerComment> implements AnswerCommentService {

    @Override
    public List<AnswerComment> listByAnswerId(Long answerId) {
        return baseDao.listByAnswerId(answerId);
    }

    @Override
    public List<AnswerComment> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<AnswerComment> listByParentId(Long parentId) {
        return baseDao.listByParentId(parentId);
    }

    @Override
    public List<AnswerComment> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}