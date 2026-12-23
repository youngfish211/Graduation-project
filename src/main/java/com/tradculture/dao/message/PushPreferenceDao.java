package com.tradculture.dao.message;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.message.PushPreference;
import java.util.List;

/**
 * 按商品/活动/文化资讯等类别管理推送偏好 数据访问接口。
 */
public interface PushPreferenceDao extends BaseDao<PushPreference> {

    /**
     * 根据 user_id 查询列表。
     */
    List<PushPreference> listByUserId(Long userId);
}