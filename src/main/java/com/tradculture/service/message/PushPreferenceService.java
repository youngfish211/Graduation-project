package com.tradculture.service.message;

import com.tradculture.entity.message.PushPreference;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 按商品/活动/文化资讯等类别管理推送偏好 业务服务接口。
 */
public interface PushPreferenceService extends BaseService<PushPreference> {

    /**
     * 根据 user_id 查询列表。
     */
    List<PushPreference> listByUserId(Long userId);
}