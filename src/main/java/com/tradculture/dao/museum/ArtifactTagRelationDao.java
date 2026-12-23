package com.tradculture.dao.museum;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.museum.ArtifactTagRelation;
import java.util.List;

/**
 * 文物与标签多对多 数据访问接口。
 */
public interface ArtifactTagRelationDao extends BaseDao<ArtifactTagRelation> {

    /**
     * 根据 artifact_id 查询列表。
     */
    List<ArtifactTagRelation> listByArtifactId(Long artifactId);

    /**
     * 根据 tag_id 查询列表。
     */
    List<ArtifactTagRelation> listByTagId(Long tagId);
}