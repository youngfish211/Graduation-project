package com.tradculture.service.sys;

import com.tradculture.entity.sys.SysPermission;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 权限表 业务服务接口。
 */
public interface SysPermissionService extends BaseService<SysPermission> {

    /**
     * 根据 permission_code 查询单条记录。
     */
    SysPermission getByPermissionCode(String permissionCode);
}