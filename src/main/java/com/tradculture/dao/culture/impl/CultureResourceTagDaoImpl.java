package com.tradculture.dao.culture.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.culture.CultureResourceTagDao;
import com.tradculture.entity.culture.CultureResourceTag;
import com.tradculture.mapper.culture.CultureResourceTagMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文化资源与标签多对多 数据访问实现。
 */
@Repository
public class CultureResourceTagDaoImpl extends BaseDaoImpl<CultureResourceTagMapper, CultureResourceTag> implements CultureResourceTagDao {

    /**
     * 根据 resource_id 查询列表。
     */
    @Override
    public List<CultureResourceTag> listByResourceId(Long resourceId) {
        return list(new LambdaQueryWrapper<CultureResourceTag>()
                            .eq(CultureResourceTag::getResourceId, resourceId));
    }

    /**
     * 根据 tag_id 查询列表。
     */
    @Override
    public List<CultureResourceTag> listByTagId(Long tagId) {
        return list(new LambdaQueryWrapper<CultureResourceTag>()
                            .eq(CultureResourceTag::getTagId, tagId));
    }
}