package com.tradculture.dao.expert;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.expert.ExpertProfile;
import java.util.List;

/**
 * 认证通过后的专家公开档案 数据访问接口。
 */
public interface ExpertProfileDao extends BaseDao<ExpertProfile> {

    /**
     * 根据 user_id 查询列表。
     */
    List<ExpertProfile> listByUserId(Long userId);
}