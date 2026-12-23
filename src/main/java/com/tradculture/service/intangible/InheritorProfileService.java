package com.tradculture.service.intangible;

import com.tradculture.entity.intangible.InheritorProfile;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 传承人公开资料 业务服务接口。
 */
public interface InheritorProfileService extends BaseService<InheritorProfile> {

    /**
     * 根据 user_id 查询列表。
     */
    List<InheritorProfile> listByUserId(Long userId);
}