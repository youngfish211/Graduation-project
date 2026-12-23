package com.tradculture.service.recognition;

import com.tradculture.entity.recognition.RecognitionFeedback;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 识别反馈，人工审核后才可作为训练数据 业务服务接口。
 */
public interface RecognitionFeedbackService extends BaseService<RecognitionFeedback> {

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