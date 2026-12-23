package com.tradculture.dao.recognition.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recognition.RecognitionFeedbackDao;
import com.tradculture.entity.recognition.RecognitionFeedback;
import com.tradculture.mapper.recognition.RecognitionFeedbackMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 识别反馈，人工审核后才可作为训练数据 数据访问实现。
 */
@Repository
public class RecognitionFeedbackDaoImpl extends BaseDaoImpl<RecognitionFeedbackMapper, RecognitionFeedback> implements RecognitionFeedbackDao {

    /**
     * 根据 task_id 查询列表。
     */
    @Override
    public List<RecognitionFeedback> listByTaskId(Long taskId) {
        return list(new LambdaQueryWrapper<RecognitionFeedback>()
                            .eq(RecognitionFeedback::getTaskId, taskId));
    }

    /**
     * 根据 candidate_id 查询列表。
     */
    @Override
    public List<RecognitionFeedback> listByCandidateId(Long candidateId) {
        return list(new LambdaQueryWrapper<RecognitionFeedback>()
                            .eq(RecognitionFeedback::getCandidateId, candidateId));
    }

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<RecognitionFeedback> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<RecognitionFeedback>()
                            .eq(RecognitionFeedback::getUserId, userId));
    }

    /**
     * 根据 reviewed_by 查询列表。
     */
    @Override
    public List<RecognitionFeedback> listByReviewedBy(Long reviewedBy) {
        return list(new LambdaQueryWrapper<RecognitionFeedback>()
                            .eq(RecognitionFeedback::getReviewedBy, reviewedBy));
    }
}