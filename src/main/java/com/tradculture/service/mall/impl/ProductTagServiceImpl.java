package com.tradculture.service.mall.impl;

import com.tradculture.dao.mall.ProductTagDao;
import com.tradculture.entity.mall.ProductTag;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.mall.ProductTagService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 传统工艺/节日主题/文化地域标签 业务服务实现。
 */
@Service
public class ProductTagServiceImpl extends BaseServiceImpl<ProductTagDao, ProductTag> implements ProductTagService {

    @Override
    public ProductTag getByTagName(String tagName) {
        return baseDao.getByTagName(tagName);
    }
}