package com.tradculture.service.recognition.impl;

import com.tradculture.dao.recognition.RecognitionCandidateDao;
import com.tradculture.entity.recognition.RecognitionCandidate;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recognition.RecognitionCandidateService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 识别任务候选文物结果 业务服务实现。
 */
@Service
public class RecognitionCandidateServiceImpl extends BaseServiceImpl<RecognitionCandidateDao, RecognitionCandidate> implements RecognitionCandidateService {

    @Override
    public List<RecognitionCandidate> listByTaskId(Long taskId) {
        return baseDao.listByTaskId(taskId);
    }

    @Override
    public List<RecognitionCandidate> listByArtifactId(Long artifactId) {
        return baseDao.listByArtifactId(artifactId);
    }
}