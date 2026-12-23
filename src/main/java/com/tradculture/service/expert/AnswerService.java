package com.tradculture.service.expert;

import com.tradculture.entity.expert.Answer;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 问题回答 业务服务接口。
 */
public interface AnswerService extends BaseService<Answer> {

    /**
     * 根据 question_id 查询列表。
     */
    List<Answer> listByQuestionId(Long questionId);

    /**
     * 根据 user_id 查询列表。
     */
    List<Answer> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<Answer> listByStatus(Integer status);
}