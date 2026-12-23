package com.tradculture.dao.expert;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.expert.AnswerComment;
import java.util.List;

/**
 * 回答下的评论/回复 数据访问接口。
 */
public interface AnswerCommentDao extends BaseDao<AnswerComment> {

    /**
     * 根据 answer_id 查询列表。
     */
    List<AnswerComment> listByAnswerId(Long answerId);

    /**
     * 根据 user_id 查询列表。
     */
    List<AnswerComment> listByUserId(Long userId);

    /**
     * 根据 parent_id 查询列表。
     */
    List<AnswerComment> listByParentId(Long parentId);

    /**
     * 根据状态查询列表。
     */
    List<AnswerComment> listByStatus(Integer status);
}