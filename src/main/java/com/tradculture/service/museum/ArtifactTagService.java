package com.tradculture.service.museum;

import com.tradculture.entity.museum.ArtifactTag;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 器型/纹饰/材质/工艺标签 业务服务接口。
 */
public interface ArtifactTagService extends BaseService<ArtifactTag> {

    /**
     * 根据 tag_name 查询单条记录。
     */
    ArtifactTag getByTagName(String tagName);
}