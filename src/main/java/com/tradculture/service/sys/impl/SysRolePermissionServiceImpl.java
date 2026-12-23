package com.tradculture.service.sys.impl;

import com.tradculture.dao.sys.SysRolePermissionDao;
import com.tradculture.entity.sys.SysRolePermission;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.sys.SysRolePermissionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 角色与权限多对多 业务服务实现。
 */
@Service
public class SysRolePermissionServiceImpl extends BaseServiceImpl<SysRolePermissionDao, SysRolePermission> implements SysRolePermissionService {

    @Override
    public List<SysRolePermission> listByRoleId(Long roleId) {
        return baseDao.listByRoleId(roleId);
    }

    @Override
    public List<SysRolePermission> listByPermissionId(Long permissionId) {
        return baseDao.listByPermissionId(permissionId);
    }
}