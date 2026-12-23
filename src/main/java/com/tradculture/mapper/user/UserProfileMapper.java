package com.tradculture.mapper.user;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.user.UserProfile;
import org.apache.ibatis.annotations.Mapper;

/**
 * 个人资料扩展表 Mapper（IO接口）。
 */
@Mapper
public interface UserProfileMapper extends BaseMapper<UserProfile> {
}
