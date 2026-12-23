package com.tradculture.service.museum.impl;

import com.tradculture.dao.museum.ArtifactDao;
import com.tradculture.entity.museum.Artifact;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.museum.ArtifactService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文物/展品知识主表 业务服务实现。
 */
@Service
public class ArtifactServiceImpl extends BaseServiceImpl<ArtifactDao, Artifact> implements ArtifactService {

    @Override
    public List<Artifact> listByCategoryId(Long categoryId) {
        return baseDao.listByCategoryId(categoryId);
    }
}