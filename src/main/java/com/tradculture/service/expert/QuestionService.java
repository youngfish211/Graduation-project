package com.tradculture.service.expert;

import com.tradculture.entity.expert.Question;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 专家交流问题 业务服务接口。
 */
public interface QuestionService extends BaseService<Question> {

    /**
     * 根据 user_id 查询列表。
     */
    List<Question> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<Question> listByStatus(Integer status);
}