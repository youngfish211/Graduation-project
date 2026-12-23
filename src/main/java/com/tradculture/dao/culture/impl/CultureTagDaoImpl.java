package com.tradculture.dao.culture.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.culture.CultureTagDao;
import com.tradculture.entity.culture.CultureTag;
import com.tradculture.mapper.culture.CultureTagMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文化主题/地域/技艺标签 数据访问实现。
 */
@Repository
public class CultureTagDaoImpl extends BaseDaoImpl<CultureTagMapper, CultureTag> implements CultureTagDao {

    /**
     * 根据 tag_name 查询单条记录。
     */
    @Override
    public CultureTag getByTagName(String tagName) {
        return getOne(new LambdaQueryWrapper<CultureTag>()
                            .eq(CultureTag::getTagName, tagName), false);
    }
}