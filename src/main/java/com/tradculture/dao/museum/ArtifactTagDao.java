package com.tradculture.dao.museum;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.museum.ArtifactTag;
import java.util.List;

/**
 * 器型/纹饰/材质/工艺标签 数据访问接口。
 */
public interface ArtifactTagDao extends BaseDao<ArtifactTag> {

    /**
     * 根据 tag_name 查询单条记录。
     */
    ArtifactTag getByTagName(String tagName);
}