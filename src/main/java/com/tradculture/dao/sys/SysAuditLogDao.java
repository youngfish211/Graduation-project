package com.tradculture.dao.sys;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.sys.SysAuditLog;
import java.util.List;

/**
 * 管理员及关键操作审计日志 数据访问接口。
 */
public interface SysAuditLogDao extends BaseDao<SysAuditLog> {

    /**
     * 根据 operator_user_id 查询列表。
     */
    List<SysAuditLog> listByOperatorUserId(Long operatorUserId);
}