package com.tradculture.mapper.expert;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.expert.AnswerComment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 回答下的评论/回复 Mapper（IO接口）。
 */
@Mapper
public interface AnswerCommentMapper extends BaseMapper<AnswerComment> {
}
