package com.tradculture.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.sys.SysPermission;
import org.apache.ibatis.annotations.Mapper;

/**
 * 权限表 Mapper（IO接口）。
 */
@Mapper
public interface SysPermissionMapper extends BaseMapper<SysPermission> {
}
