package com.tradculture.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.sys.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 账号认证主表 Mapper（IO接口）。
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
}
