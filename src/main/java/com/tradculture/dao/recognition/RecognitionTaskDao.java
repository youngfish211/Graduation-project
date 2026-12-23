package com.tradculture.dao.recognition;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recognition.RecognitionTask;
import java.util.List;

/**
 * 图片识别请求任务 数据访问接口。
 */
public interface RecognitionTaskDao extends BaseDao<RecognitionTask> {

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