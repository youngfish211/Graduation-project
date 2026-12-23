package com.tradculture.dao.recognition;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.recognition.RecognitionModelVersion;
import java.util.List;

/**
 * 识别模型版本登记 数据访问接口。
 */
public interface RecognitionModelVersionDao extends BaseDao<RecognitionModelVersion> {

    /**
     * 根据状态查询列表。
     */
    List<RecognitionModelVersion> listByStatus(Integer status);
}