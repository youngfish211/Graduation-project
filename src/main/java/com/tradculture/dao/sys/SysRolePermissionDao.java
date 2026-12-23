package com.tradculture.dao.sys;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.sys.SysRolePermission;
import java.util.List;

/**
 * 角色与权限多对多 数据访问接口。
 */
public interface SysRolePermissionDao extends BaseDao<SysRolePermission> {

    /**
     * 根据 role_id 查询列表。
     */
    List<SysRolePermission> listByRoleId(Long roleId);

    /**
     * 根据 permission_id 查询列表。
     */
    List<SysRolePermission> listByPermissionId(Long permissionId);
}