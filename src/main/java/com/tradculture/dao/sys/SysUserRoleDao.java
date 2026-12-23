package com.tradculture.dao.sys;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.sys.SysUserRole;
import java.util.List;

/**
 * 用户与角色多对多 数据访问接口。
 */
public interface SysUserRoleDao extends BaseDao<SysUserRole> {

    /**
     * 根据 user_id 查询列表。
     */
    List<SysUserRole> listByUserId(Long userId);

    /**
     * 根据 role_id 查询列表。
     */
    List<SysUserRole> listByRoleId(Long roleId);
}