package com.tradculture.dao.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.sys.SysAuditLogDao;
import com.tradculture.entity.sys.SysAuditLog;
import com.tradculture.mapper.sys.SysAuditLogMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 管理员及关键操作审计日志 数据访问实现。
 */
@Repository
public class SysAuditLogDaoImpl extends BaseDaoImpl<SysAuditLogMapper, SysAuditLog> implements SysAuditLogDao {

    /**
     * 根据 operator_user_id 查询列表。
     */
    @Override
    public List<SysAuditLog> listByOperatorUserId(Long operatorUserId) {
        return list(new LambdaQueryWrapper<SysAuditLog>()
                            .eq(SysAuditLog::getOperatorUserId, operatorUserId));
    }
}