package com.tradculture.service.recognition.impl;

import com.tradculture.dao.recognition.RecognitionTaskDao;
import com.tradculture.entity.recognition.RecognitionTask;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recognition.RecognitionTaskService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 图片识别请求任务 业务服务实现。
 */
@Service
public class RecognitionTaskServiceImpl extends BaseServiceImpl<RecognitionTaskDao, RecognitionTask> implements RecognitionTaskService {

    @Override
    public List<RecognitionTask> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<RecognitionTask> listByUploadFileId(Long uploadFileId) {
        return baseDao.listByUploadFileId(uploadFileId);
    }

    @Override
    public List<RecognitionTask> listByModelVersionId(Long modelVersionId) {
        return baseDao.listByModelVersionId(modelVersionId);
    }

    @Override
    public List<RecognitionTask> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}