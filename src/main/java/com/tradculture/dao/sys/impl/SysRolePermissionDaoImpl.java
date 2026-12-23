package com.tradculture.dao.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.sys.SysRolePermissionDao;
import com.tradculture.entity.sys.SysRolePermission;
import com.tradculture.mapper.sys.SysRolePermissionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 角色与权限多对多 数据访问实现。
 */
@Repository
public class SysRolePermissionDaoImpl extends BaseDaoImpl<SysRolePermissionMapper, SysRolePermission> implements SysRolePermissionDao {

    /**
     * 根据 role_id 查询列表。
     */
    @Override
    public List<SysRolePermission> listByRoleId(Long roleId) {
        return list(new LambdaQueryWrapper<SysRolePermission>()
                            .eq(SysRolePermission::getRoleId, roleId));
    }

    /**
     * 根据 permission_id 查询列表。
     */
    @Override
    public List<SysRolePermission> listByPermissionId(Long permissionId) {
        return list(new LambdaQueryWrapper<SysRolePermission>()
                            .eq(SysRolePermission::getPermissionId, permissionId));
    }
}