package com.tradculture.dao.sys;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.sys.SysRole;
import java.util.List;

/**
 * 角色字典表 数据访问接口。
 */
public interface SysRoleDao extends BaseDao<SysRole> {

    /**
     * 根据 role_code 查询单条记录。
     */
    SysRole getByRoleCode(String roleCode);

    /**
     * 根据状态查询列表。
     */
    List<SysRole> listByStatus(Integer status);
}