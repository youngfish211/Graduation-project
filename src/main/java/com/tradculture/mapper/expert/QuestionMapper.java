package com.tradculture.mapper.expert;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.expert.Question;
import org.apache.ibatis.annotations.Mapper;

/**
 * 专家交流问题 Mapper（IO接口）。
 */
@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
}
