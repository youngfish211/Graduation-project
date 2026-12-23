package com.tradculture.service.expert;

import com.tradculture.entity.expert.ExpertProfile;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 认证通过后的专家公开档案 业务服务接口。
 */
public interface ExpertProfileService extends BaseService<ExpertProfile> {

    /**
     * 根据 user_id 查询列表。
     */
    List<ExpertProfile> listByUserId(Long userId);
}