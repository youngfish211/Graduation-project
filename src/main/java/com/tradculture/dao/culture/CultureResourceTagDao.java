package com.tradculture.dao.culture;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.culture.CultureResourceTag;
import java.util.List;

/**
 * 文化资源与标签多对多 数据访问接口。
 */
public interface CultureResourceTagDao extends BaseDao<CultureResourceTag> {

    /**
     * 根据 resource_id 查询列表。
     */
    List<CultureResourceTag> listByResourceId(Long resourceId);

    /**
     * 根据 tag_id 查询列表。
     */
    List<CultureResourceTag> listByTagId(Long tagId);
}