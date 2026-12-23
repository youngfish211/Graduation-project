package com.tradculture.dao.recognition;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recognition.RecognitionFeedback;
import java.util.List;

/**
 * 识别反馈，人工审核后才可作为训练数据 数据访问接口。
 */
public interface RecognitionFeedbackDao extends BaseDao<RecognitionFeedback> {

    /**
     * 根据 task_id 查询列表。
     */
    List<RecognitionFeedback> listByTaskId(Long taskId);

    /**
     * 根据 candidate_id 查询列表。
     */
    List<RecognitionFeedback> listByCandidateId(Long candidateId);

    /**
     * 根据 user_id 查询列表。
     */
    List<RecognitionFeedback> listByUserId(Long userId);

    /**
     * 根据 reviewed_by 查询列表。
     */
    List<RecognitionFeedback> listByReviewedBy(Long reviewedBy);
}