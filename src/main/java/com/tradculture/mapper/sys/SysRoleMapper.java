package com.tradculture.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.sys.SysRole;
import org.apache.ibatis.annotations.Mapper;

/**
 * 角色字典表 Mapper（IO接口）。
 */
@Mapper
public interface SysRoleMapper extends BaseMapper<SysRole> {
}
