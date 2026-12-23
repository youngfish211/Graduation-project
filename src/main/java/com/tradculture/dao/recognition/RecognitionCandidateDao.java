package com.tradculture.dao.recognition;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recognition.RecognitionCandidate;
import java.util.List;

/**
 * 识别任务候选文物结果 数据访问接口。
 */
public interface RecognitionCandidateDao extends BaseDao<RecognitionCandidate> {

    /**
     * 根据 task_id 查询列表。
     */
    List<RecognitionCandidate> listByTaskId(Long taskId);

    /**
     * 根据 artifact_id 查询列表。
     */
    List<RecognitionCandidate> listByArtifactId(Long artifactId);
}