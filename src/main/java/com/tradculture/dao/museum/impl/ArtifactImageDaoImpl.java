package com.tradculture.dao.museum.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.museum.ArtifactImageDao;
import com.tradculture.entity.museum.ArtifactImage;
import com.tradculture.mapper.museum.ArtifactImageMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文物主图/局部图/细节图 数据访问实现。
 */
@Repository
public class ArtifactImageDaoImpl extends BaseDaoImpl<ArtifactImageMapper, ArtifactImage> implements ArtifactImageDao {

    /**
     * 根据 artifact_id 查询列表。
     */
    @Override
    public List<ArtifactImage> listByArtifactId(Long artifactId) {
        return list(new LambdaQueryWrapper<ArtifactImage>()
                            .eq(ArtifactImage::getArtifactId, artifactId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @Override
    public List<ArtifactImage> listByFileId(Long fileId) {
        return list(new LambdaQueryWrapper<ArtifactImage>()
                            .eq(ArtifactImage::getFileId, fileId));
    }
}