package com.tradculture.dao.museum.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.museum.ArtifactTagDao;
import com.tradculture.entity.museum.ArtifactTag;
import com.tradculture.mapper.museum.ArtifactTagMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 器型/纹饰/材质/工艺标签 数据访问实现。
 */
@Repository
public class ArtifactTagDaoImpl extends BaseDaoImpl<ArtifactTagMapper, ArtifactTag> implements ArtifactTagDao {

    /**
     * 根据 tag_name 查询单条记录。
     */
    @Override
    public ArtifactTag getByTagName(String tagName) {
        return getOne(new LambdaQueryWrapper<ArtifactTag>()
                            .eq(ArtifactTag::getTagName, tagName), false);
    }
}