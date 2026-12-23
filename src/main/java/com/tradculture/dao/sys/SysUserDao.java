package com.tradculture.dao.sys;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.sys.SysUser;
import java.util.List;

/**
 * 账号认证主表 数据访问接口。
 */
public interface SysUserDao extends BaseDao<SysUser> {

    /**
     * 根据 username 查询单条记录。
     */
    SysUser getByUsername(String username);

    /**
     * 根据 email 查询单条记录。
     */
    SysUser getByEmail(String email);

    /**
     * 根据 phone 查询单条记录。
     */
    SysUser getByPhone(String phone);

    /**
     * 根据状态查询列表。
     */
    List<SysUser> listByStatus(Integer status);
}