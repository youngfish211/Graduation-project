package com.tradculture.dao.mall.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.mall.ProductTagDao;
import com.tradculture.entity.mall.ProductTag;
import com.tradculture.mapper.mall.ProductTagMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 传统工艺/节日主题/文化地域标签 数据访问实现。
 */
@Repository
public class ProductTagDaoImpl extends BaseDaoImpl<ProductTagMapper, ProductTag> implements ProductTagDao {

    /**
     * 根据 tag_name 查询单条记录。
     */
    @Override
    public ProductTag getByTagName(String tagName) {
        return getOne(new LambdaQueryWrapper<ProductTag>()
                            .eq(ProductTag::getTagName, tagName), false);
    }
}