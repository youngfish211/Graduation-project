package com.tradculture.dao.museum;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.museum.ArtifactImage;
import java.util.List;

/**
 * 文物主图/局部图/细节图 数据访问接口。
 */
public interface ArtifactImageDao extends BaseDao<ArtifactImage> {

    /**
     * 根据 artifact_id 查询列表。
     */
    List<ArtifactImage> listByArtifactId(Long artifactId);

    /**
     * 根据 file_id 查询列表。
     */
    List<ArtifactImage> listByFileId(Long fileId);
}