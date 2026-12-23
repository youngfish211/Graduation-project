package com.tradculture.service.culture.impl;

import com.tradculture.dao.culture.CultureTagDao;
import com.tradculture.entity.culture.CultureTag;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.culture.CultureTagService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 文化主题/地域/技艺标签 业务服务实现。
 */
@Service
public class CultureTagServiceImpl extends BaseServiceImpl<CultureTagDao, CultureTag> implements CultureTagService {

    @Override
    public CultureTag getByTagName(String tagName) {
        return baseDao.getByTagName(tagName);
    }
}