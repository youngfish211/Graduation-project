package com.tradculture.service.sys;

import com.tradculture.entity.sys.SysAuditLog;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 管理员及关键操作审计日志 业务服务接口。
 */
public interface SysAuditLogService extends BaseService<SysAuditLog> {

    /**
     * 根据 operator_user_id 查询列表。
     */
    List<SysAuditLog> listByOperatorUserId(Long operatorUserId);
}