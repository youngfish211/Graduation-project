package com.tradculture.service.sys.impl;

import com.tradculture.dao.sys.SysAuditLogDao;
import com.tradculture.entity.sys.SysAuditLog;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.sys.SysAuditLogService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 管理员及关键操作审计日志 业务服务实现。
 */
@Service
public class SysAuditLogServiceImpl extends BaseServiceImpl<SysAuditLogDao, SysAuditLog> implements SysAuditLogService {

    @Override
    public List<SysAuditLog> listByOperatorUserId(Long operatorUserId) {
        return baseDao.listByOperatorUserId(operatorUserId);
    }
}