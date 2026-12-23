package com.tradculture.service.culture;

import com.tradculture.entity.culture.CultureTag;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文化主题/地域/技艺标签 业务服务接口。
 */
public interface CultureTagService extends BaseService<CultureTag> {

    /**
     * 根据 tag_name 查询单条记录。
     */
    CultureTag getByTagName(String tagName);
}