package com.tradculture.dao.mall;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.mall.ProductTag;
import java.util.List;

/**
 * 传统工艺/节日主题/文化地域标签 数据访问接口。
 */
public interface ProductTagDao extends BaseDao<ProductTag> {

    /**
     * 根据 tag_name 查询单条记录。
     */
    ProductTag getByTagName(String tagName);
}