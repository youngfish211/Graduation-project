package com.tradculture.dao.recognition.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recognition.RecognitionTaskDao;
import com.tradculture.entity.recognition.RecognitionTask;
import com.tradculture.mapper.recognition.RecognitionTaskMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 图片识别请求任务 数据访问实现。
 */
@Repository
public class RecognitionTaskDaoImpl extends BaseDaoImpl<RecognitionTaskMapper, RecognitionTask> implements RecognitionTaskDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<RecognitionTask> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<RecognitionTask>()
                            .eq(RecognitionTask::getUserId, userId));
    }

    /**
     * 根据 upload_file_id 查询列表。
     */
    @Override
    public List<RecognitionTask> listByUploadFileId(Long uploadFileId) {
        return list(new LambdaQueryWrapper<RecognitionTask>()
                            .eq(RecognitionTask::getUploadFileId, uploadFileId));
    }

    /**
     * 根据 model_version_id 查询列表。
     */
    @Override
    public List<RecognitionTask> listByModelVersionId(Long modelVersionId) {
        return list(new LambdaQueryWrapper<RecognitionTask>()
                            .eq(RecognitionTask::getModelVersionId, modelVersionId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<RecognitionTask> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<RecognitionTask>()
                            .eq(RecognitionTask::getStatus, status));
    }
}