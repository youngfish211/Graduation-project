package com.tradculture.service.sys.impl;

import com.tradculture.dao.sys.SysPermissionDao;
import com.tradculture.entity.sys.SysPermission;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.sys.SysPermissionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 权限表 业务服务实现。
 */
@Service
public class SysPermissionServiceImpl extends BaseServiceImpl<SysPermissionDao, SysPermission> implements SysPermissionService {

    @Override
    public SysPermission getByPermissionCode(String permissionCode) {
        return baseDao.getByPermissionCode(permissionCode);
    }
}