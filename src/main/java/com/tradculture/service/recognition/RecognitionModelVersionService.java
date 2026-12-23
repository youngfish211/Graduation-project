package com.tradculture.service.recognition;

import com.tradculture.entity.recognition.RecognitionModelVersion;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 识别模型版本登记 业务服务接口。
 */
public interface RecognitionModelVersionService extends BaseService<RecognitionModelVersion> {

    /**
     * 根据状态查询列表。
     */
    List<RecognitionModelVersion> listByStatus(Integer status);
}