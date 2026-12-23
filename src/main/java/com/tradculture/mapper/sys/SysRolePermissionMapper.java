package com.tradculture.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.sys.SysRolePermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色与权限多对多 Mapper（IO接口）。
 */
@Mapper
public interface SysRolePermissionMapper extends BaseMapper<SysRolePermission> {
}
