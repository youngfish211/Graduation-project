package com.tradculture.mapper.community;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.community.CommunityComment;
import org.apache.ibatis.annotations.Mapper;

/**
 * 动态评论及回复 Mapper（IO接口）。
 */
@Mapper
public interface CommunityCommentMapper extends BaseMapper<CommunityComment> {
}
