package com.tradculture.dao.expert;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.expert.ExpertApplication;
import java.util.List;

/**
 * 专家申请记录 数据访问接口。
 */
public interface ExpertApplicationDao extends BaseDao<ExpertApplication> {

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