package com.tradculture.service.recognition.impl;

import com.tradculture.dao.recognition.RecognitionModelVersionDao;
import com.tradculture.entity.recognition.RecognitionModelVersion;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.recognition.RecognitionModelVersionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 识别模型版本登记 业务服务实现。
 */
@Service
public class RecognitionModelVersionServiceImpl extends BaseServiceImpl<RecognitionModelVersionDao, RecognitionModelVersion> implements RecognitionModelVersionService {

    @Override
    public List<RecognitionModelVersion> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}