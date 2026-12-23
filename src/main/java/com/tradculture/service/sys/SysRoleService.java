package com.tradculture.service.sys;

import com.tradculture.entity.sys.SysRole;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 角色字典表 业务服务接口。
 */
public interface SysRoleService extends BaseService<SysRole> {

    /**
     * 根据 role_code 查询单条记录。
     */
    SysRole getByRoleCode(String roleCode);

    /**
     * 根据状态查询列表。
     */
    List<SysRole> listByStatus(Integer status);
}