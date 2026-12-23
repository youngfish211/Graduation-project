package com.tradculture.service.sys;

import com.tradculture.entity.sys.SysUser;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 账号认证主表 业务服务接口。
 */
public interface SysUserService extends BaseService<SysUser> {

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