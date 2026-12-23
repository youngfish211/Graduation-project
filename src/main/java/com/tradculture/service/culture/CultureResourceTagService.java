package com.tradculture.service.culture;

import com.tradculture.entity.culture.CultureResourceTag;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文化资源与标签多对多 业务服务接口。
 */
public interface CultureResourceTagService extends BaseService<CultureResourceTag> {

    /**
     * 根据 resource_id 查询列表。
     */
    List<CultureResourceTag> listByResourceId(Long resourceId);

    /**
     * 根据 tag_id 查询列表。
     */
    List<CultureResourceTag> listByTagId(Long tagId);
}