package com.tradculture.service.sys.impl;

import com.tradculture.dao.sys.SysUserRoleDao;
import com.tradculture.entity.sys.SysUserRole;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.sys.SysUserRoleService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 用户与角色多对多 业务服务实现。
 */
@Service
public class SysUserRoleServiceImpl extends BaseServiceImpl<SysUserRoleDao, SysUserRole> implements SysUserRoleService {

    @Override
    public List<SysUserRole> listByUserId(Long userId) {
        return baseDao.listByUserId(userId);
    }

    @Override
    public List<SysUserRole> listByRoleId(Long roleId) {
        return baseDao.listByRoleId(roleId);
    }
}