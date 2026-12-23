package com.tradculture.service.museum;

import com.tradculture.entity.museum.Artifact;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文物/展品知识主表 业务服务接口。
 */
public interface ArtifactService extends BaseService<Artifact> {

    /**
     * 根据 category_id 查询列表。
     */
    List<Artifact> listByCategoryId(Long categoryId);
}