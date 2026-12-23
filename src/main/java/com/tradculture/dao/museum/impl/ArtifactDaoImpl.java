package com.tradculture.dao.museum.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.museum.ArtifactDao;
import com.tradculture.entity.museum.Artifact;
import com.tradculture.mapper.museum.ArtifactMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文物/展品知识主表 数据访问实现。
 */
@Repository
public class ArtifactDaoImpl extends BaseDaoImpl<ArtifactMapper, Artifact> implements ArtifactDao {

    /**
     * 根据 category_id 查询列表。
     */
    @Override
    public List<Artifact> listByCategoryId(Long categoryId) {
        return list(new LambdaQueryWrapper<Artifact>()
                            .eq(Artifact::getCategoryId, categoryId));
    }
}