package com.tradculture.mapper.sys;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.sys.SysAuditLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 管理员及关键操作审计日志 Mapper（IO接口）。
 */
@Mapper
public interface SysAuditLogMapper extends BaseMapper<SysAuditLog> {
}
