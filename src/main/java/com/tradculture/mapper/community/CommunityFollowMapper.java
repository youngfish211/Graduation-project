package com.tradculture.mapper.community;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.community.CommunityFollow;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户关注关系 Mapper（IO接口）。
 */
@Mapper
public interface CommunityFollowMapper extends BaseMapper<CommunityFollow> {
}
