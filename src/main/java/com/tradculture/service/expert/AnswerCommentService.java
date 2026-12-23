package com.tradculture.service.expert;

import com.tradculture.entity.expert.AnswerComment;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 回答下的评论/回复 业务服务接口。
 */
public interface AnswerCommentService extends BaseService<AnswerComment> {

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