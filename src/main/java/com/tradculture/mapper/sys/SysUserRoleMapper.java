package com.tradculture.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.sys.SysUserRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户与角色多对多 Mapper（IO接口）。
 */
@Mapper
public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {
}
