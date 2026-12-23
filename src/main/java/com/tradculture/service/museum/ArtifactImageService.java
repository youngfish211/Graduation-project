package com.tradculture.service.museum;

import com.tradculture.entity.museum.ArtifactImage;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文物主图/局部图/细节图 业务服务接口。
 */
public interface ArtifactImageService extends BaseService<ArtifactImage> {

    /**
     * 根据 artifact_id 查询列表。
     */
    List<ArtifactImage> listByArtifactId(Long artifactId);

    /**
     * 根据 file_id 查询列表。
     */
    List<ArtifactImage> listByFileId(Long fileId);
}