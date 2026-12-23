package com.tradculture.service.mall;

import com.tradculture.entity.mall.ProductTag;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 传统工艺/节日主题/文化地域标签 业务服务接口。
 */
public interface ProductTagService extends BaseService<ProductTag> {

    /**
     * 根据 tag_name 查询单条记录。
     */
    ProductTag getByTagName(String tagName);
}