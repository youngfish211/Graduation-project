package com.tradculture.service.expert.impl;

import com.tradculture.dao.expert.ExpertApplicationFileDao;
import com.tradculture.entity.expert.ExpertApplicationFile;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.expert.ExpertApplicationFileService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 专家申请证明材料 业务服务实现。
 */
@Service
public class ExpertApplicationFileServiceImpl extends BaseServiceImpl<ExpertApplicationFileDao, ExpertApplicationFile> implements ExpertApplicationFileService {

    @Override
    public List<ExpertApplicationFile> listByApplicationId(Long applicationId) {
        return baseDao.listByApplicationId(applicationId);
    }

    @Override
    public List<ExpertApplicationFile> listByFileId(Long fileId) {
        return baseDao.listByFileId(fileId);
    }
}