package com.tradculture.service.museum.impl;

import com.tradculture.dao.museum.ArtifactTagRelationDao;
import com.tradculture.entity.museum.ArtifactTagRelation;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.museum.ArtifactTagRelationService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文物与标签多对多 业务服务实现。
 */
@Service
public class ArtifactTagRelationServiceImpl extends BaseServiceImpl<ArtifactTagRelationDao, ArtifactTagRelation> implements ArtifactTagRelationService {

    @Override
    public List<ArtifactTagRelation> listByArtifactId(Long artifactId) {
        return baseDao.listByArtifactId(artifactId);
    }

    @Override
    public List<ArtifactTagRelation> listByTagId(Long tagId) {
        return baseDao.listByTagId(tagId);
    }
}