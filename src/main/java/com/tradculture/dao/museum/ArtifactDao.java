package com.tradculture.dao.museum;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.museum.Artifact;
import java.util.List;

/**
 * 文物/展品知识主表 数据访问接口。
 */
public interface ArtifactDao extends BaseDao<Artifact> {

    /**
     * 根据 category_id 查询列表。
     */
    List<Artifact> listByCategoryId(Long categoryId);
}