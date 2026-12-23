package com.tradculture.service.sys.impl;

import com.tradculture.dao.sys.SysUserDao;
import com.tradculture.entity.sys.SysUser;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.sys.SysUserService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 账号认证主表 业务服务实现。
 */
@Service
public class SysUserServiceImpl extends BaseServiceImpl<SysUserDao, SysUser> implements SysUserService {

    @Override
    public SysUser getByUsername(String username) {
        return baseDao.getByUsername(username);
    }

    @Override
    public SysUser getByEmail(String email) {
        return baseDao.getByEmail(email);
    }

    @Override
    public SysUser getByPhone(String phone) {
        return baseDao.getByPhone(phone);
    }

    @Override
    public List<SysUser> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}