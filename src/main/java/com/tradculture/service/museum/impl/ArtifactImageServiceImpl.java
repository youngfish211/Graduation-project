package com.tradculture.service.museum.impl;

import com.tradculture.dao.museum.ArtifactImageDao;
import com.tradculture.entity.museum.ArtifactImage;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.museum.ArtifactImageService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文物主图/局部图/细节图 业务服务实现。
 */
@Service
public class ArtifactImageServiceImpl extends BaseServiceImpl<ArtifactImageDao, ArtifactImage> implements ArtifactImageService {

    @Override
    public List<ArtifactImage> listByArtifactId(Long artifactId) {
        return baseDao.listByArtifactId(artifactId);
    }

    @Override
    public List<ArtifactImage> listByFileId(Long fileId) {
        return baseDao.listByFileId(fileId);
    }
}