package com.tradculture.service.museum;

import com.tradculture.entity.museum.ArtifactTagRelation;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文物与标签多对多 业务服务接口。
 */
public interface ArtifactTagRelationService extends BaseService<ArtifactTagRelation> {

    /**
     * 根据 artifact_id 查询列表。
     */
    List<ArtifactTagRelation> listByArtifactId(Long artifactId);

    /**
     * 根据 tag_id 查询列表。
     */
    List<ArtifactTagRelation> listByTagId(Long tagId);
}