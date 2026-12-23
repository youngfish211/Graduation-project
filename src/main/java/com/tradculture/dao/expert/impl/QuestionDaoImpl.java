package com.tradculture.dao.expert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.expert.QuestionDao;
import com.tradculture.entity.expert.Question;
import com.tradculture.mapper.expert.QuestionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 专家交流问题 数据访问实现。
 */
@Repository
public class QuestionDaoImpl extends BaseDaoImpl<QuestionMapper, Question> implements QuestionDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<Question> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<Question>()
                            .eq(Question::getUserId, userId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<Question> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<Question>()
                            .eq(Question::getStatus, status));
    }
}