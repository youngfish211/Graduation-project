package com.tradculture.dao.intangible;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.intangible.InheritorProfile;
import java.util.List;

/**
 * 传承人公开资料 数据访问接口。
 */
public interface InheritorProfileDao extends BaseDao<InheritorProfile> {

    /**
     * 根据 user_id 查询列表。
     */
    List<InheritorProfile> listByUserId(Long userId);
}