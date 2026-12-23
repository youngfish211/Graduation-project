package com.tradculture.mapper.user;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.user.UserFavorite;
import org.apache.ibatis.annotations.Mapper;

/**
 * 统一收藏表，多态关联由业务层校验 Mapper（IO接口）。
 */
@Mapper
public interface UserFavoriteMapper extends BaseMapper<UserFavorite> {
}
