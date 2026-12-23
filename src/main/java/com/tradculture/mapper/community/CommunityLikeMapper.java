package com.tradculture.mapper.community;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.community.CommunityLike;
import org.apache.ibatis.annotations.Mapper;

/**
 * 动态/评论点赞关系，多态关联 Mapper（IO接口）。
 */
@Mapper
public interface CommunityLikeMapper extends BaseMapper<CommunityLike> {
}
