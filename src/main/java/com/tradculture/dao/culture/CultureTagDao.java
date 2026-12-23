package com.tradculture.dao.culture;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.culture.CultureTag;
import java.util.List;

/**
 * 文化主题/地域/技艺标签 数据访问接口。
 */
public interface CultureTagDao extends BaseDao<CultureTag> {

    /**
     * 根据 tag_name 查询单条记录。
     */
    CultureTag getByTagName(String tagName);
}