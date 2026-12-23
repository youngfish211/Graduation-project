package com.tradculture.dao.museum.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.museum.ArtifactTagRelationDao;
import com.tradculture.entity.museum.ArtifactTagRelation;
import com.tradculture.mapper.museum.ArtifactTagRelationMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文物与标签多对多 数据访问实现。
 */
@Repository
public class ArtifactTagRelationDaoImpl extends BaseDaoImpl<ArtifactTagRelationMapper, ArtifactTagRelation> implements ArtifactTagRelationDao {

    /**
     * 根据 artifact_id 查询列表。
     */
    @Override
    public List<ArtifactTagRelation> listByArtifactId(Long artifactId) {
        return list(new LambdaQueryWrapper<ArtifactTagRelation>()
                            .eq(ArtifactTagRelation::getArtifactId, artifactId));
    }

    /**
     * 根据 tag_id 查询列表。
     */
    @Override
    public List<ArtifactTagRelation> listByTagId(Long tagId) {
        return list(new LambdaQueryWrapper<ArtifactTagRelation>()
                            .eq(ArtifactTagRelation::getTagId, tagId));
    }
}