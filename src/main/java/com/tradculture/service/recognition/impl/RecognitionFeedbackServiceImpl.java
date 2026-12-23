package com.tradculture.service.recognition.impl;

import com.tradculture.dao.recognition.RecognitionFeedbackDao;
import com.tradculture.entity.recognition.RecognitionFeedback;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recognition.RecognitionFeedbackService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 识别反馈，人工审核后才可作为训练数据 业务服务实现。
 */
@Service
public class RecognitionFeedbackServiceImpl extends BaseServiceImpl<RecognitionFeedbackDao, RecognitionFeedback> implements RecognitionFeedbackService {

    @Override
    public List<RecognitionFeedback> listByTaskId(Long taskId) {
        return baseDao.listByTaskId(taskId);
    }

    @Override
    public List<RecognitionFeedback> listByCandidateId(Long candidateId) {
        return baseDao.listByCandidateId(candidateId);
    }

    @Override
    public List<RecognitionFeedback> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<RecognitionFeedback> listByReviewedBy(Long reviewedBy) {
        return baseDao.listByReviewedBy(reviewedBy);
    }
}