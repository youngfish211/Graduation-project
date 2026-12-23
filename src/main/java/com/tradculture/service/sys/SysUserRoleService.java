package com.tradculture.service.sys;

import com.tradculture.entity.sys.SysUserRole;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 用户与角色多对多 业务服务接口。
 */
public interface SysUserRoleService extends BaseService<SysUserRole> {

    /**
     * 根据 user_id 查询列表。
     */
    List<SysUserRole> listByUserId(Long userId);

    /**
     * 根据 role_id 查询列表。
     */
    List<SysUserRole> listByRoleId(Long roleId);
}