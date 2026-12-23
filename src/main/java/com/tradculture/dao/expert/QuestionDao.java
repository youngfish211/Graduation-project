package com.tradculture.dao.expert;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.expert.Question;
import java.util.List;

/**
 * 专家交流问题 数据访问接口。
 */
public interface QuestionDao extends BaseDao<Question> {

    /**
     * 根据 user_id 查询列表。
     */
    List<Question> listByUserId(Long userId);

    /**
     * 根据状态查询列表。
     */
    List<Question> listByStatus(Integer status);
}