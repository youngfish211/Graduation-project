package com.tradculture.dao.recognition.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recognition.RecognitionCandidateDao;
import com.tradculture.entity.recognition.RecognitionCandidate;
import com.tradculture.mapper.recognition.RecognitionCandidateMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 识别任务候选文物结果 数据访问实现。
 */
@Repository
public class RecognitionCandidateDaoImpl extends BaseDaoImpl<RecognitionCandidateMapper, RecognitionCandidate> implements RecognitionCandidateDao {

    /**
     * 根据 task_id 查询列表。
     */
    @Override
    public List<RecognitionCandidate> listByTaskId(Long taskId) {
        return list(new LambdaQueryWrapper<RecognitionCandidate>()
                            .eq(RecognitionCandidate::getTaskId, taskId));
    }

    /**
     * 根据 artifact_id 查询列表。
     */
    @Override
    public List<RecognitionCandidate> listByArtifactId(Long artifactId) {
        return list(new LambdaQueryWrapper<RecognitionCandidate>()
                            .eq(RecognitionCandidate::getArtifactId, artifactId));
    }
}