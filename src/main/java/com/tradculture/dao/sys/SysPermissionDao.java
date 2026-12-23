package com.tradculture.dao.sys;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.sys.SysPermission;
import java.util.List;

/**
 * 权限表 数据访问接口。
 */
public interface SysPermissionDao extends BaseDao<SysPermission> {

    /**
     * 根据 permission_code 查询单条记录。
     */
    SysPermission getByPermissionCode(String permissionCode);
}