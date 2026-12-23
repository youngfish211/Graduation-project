package com.tradculture.service.sys;

import com.tradculture.entity.sys.SysRolePermission;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 角色与权限多对多 业务服务接口。
 */
public interface SysRolePermissionService extends BaseService<SysRolePermission> {

    /**
     * 根据 role_id 查询列表。
     */
    List<SysRolePermission> listByRoleId(Long roleId);

    /**
     * 根据 permission_id 查询列表。
     */
    List<SysRolePermission> listByPermissionId(Long permissionId);
}