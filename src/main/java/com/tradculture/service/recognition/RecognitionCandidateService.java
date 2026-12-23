package com.tradculture.service.recognition;

import com.tradculture.entity.recognition.RecognitionCandidate;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 识别任务候选文物结果 业务服务接口。
 */
public interface RecognitionCandidateService extends BaseService<RecognitionCandidate> {

    /**
     * 根据 task_id 查询列表。
     */
    List<RecognitionCandidate> listByTaskId(Long taskId);

    /**
     * 根据 artifact_id 查询列表。
     */
    List<RecognitionCandidate> listByArtifactId(Long artifactId);
}