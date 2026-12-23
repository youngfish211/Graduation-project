package com.tradculture.mapper.expert;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.expert.Answer;
import org.apache.ibatis.annotations.Mapper;

/**
 * 问题回答 Mapper（IO接口）。
 */
@Mapper
public interface AnswerMapper extends BaseMapper<Answer> {
}
