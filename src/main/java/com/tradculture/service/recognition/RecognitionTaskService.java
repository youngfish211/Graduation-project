package com.tradculture.service.recognition;

import com.tradculture.entity.recognition.RecognitionTask;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 图片识别请求任务 业务服务接口。
 */
public interface RecognitionTaskService extends BaseService<RecognitionTask> {

    /**
     * 根据 user_id 查询列表。
     */
    List<RecognitionTask> listByUserId(Long userId);

    /**
     * 根据 upload_file_id 查询列表。
     */
    List<RecognitionTask> listByUploadFileId(Long uploadFileId);

    /**
     * 根据 model_version_id 查询列表。
     */
    List<RecognitionTask> listByModelVersionId(Long modelVersionId);

    /**
     * 根据状态查询列表。
     */
    List<RecognitionTask> listByStatus(Integer status);
}