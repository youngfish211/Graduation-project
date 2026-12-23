package com.tradculture.mapper.community;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.community.CommunityPost;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户动态主体 Mapper（IO接口）。
 */
@Mapper
public interface CommunityPostMapper extends BaseMapper<CommunityPost> {
}
