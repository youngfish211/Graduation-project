package com.tradculture.dao.expert;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.expert.Answer;
import java.util.List;

/**
 * 问题回答 数据访问接口。
 */
public interface AnswerDao extends BaseDao<Answer> {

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