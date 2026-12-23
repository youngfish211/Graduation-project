package com.tradculture.service.expert;

import com.tradculture.entity.expert.ExpertApplication;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 专家申请记录 业务服务接口。
 */
public interface ExpertApplicationService extends BaseService<ExpertApplication> {

    /**
     * 根据 user_id 查询列表。
     */
    List<ExpertApplication> listByUserId(Long userId);

    /**
     * 根据 reviewer_id 查询列表。
     */
    List<ExpertApplication> listByReviewerId(Long reviewerId);

    /**
     * 根据状态查询列表。
     */
    List<ExpertApplication> listByStatus(Integer status);
}