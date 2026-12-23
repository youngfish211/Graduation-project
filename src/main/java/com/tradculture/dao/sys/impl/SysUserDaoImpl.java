package com.tradculture.dao.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.sys.SysUserDao;
import com.tradculture.entity.sys.SysUser;
import com.tradculture.mapper.sys.SysUserMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 账号认证主表 数据访问实现。
 */
@Repository
public class SysUserDaoImpl extends BaseDaoImpl<SysUserMapper, SysUser> implements SysUserDao {

    /**
     * 根据 username 查询单条记录。
     */
    @Override
    public SysUser getByUsername(String username) {
        return getOne(new LambdaQueryWrapper<SysUser>()
                            .eq(SysUser::getUsername, username), false);
    }

    /**
     * 根据 email 查询单条记录。
     */
    @Override
    public SysUser getByEmail(String email) {
        return getOne(new LambdaQueryWrapper<SysUser>()
                            .eq(SysUser::getEmail, email), false);
    }

    /**
     * 根据 phone 查询单条记录。
     */
    @Override
    public SysUser getByPhone(String phone) {
        return getOne(new LambdaQueryWrapper<SysUser>()
                            .eq(SysUser::getPhone, phone), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<SysUser> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<SysUser>()
                            .eq(SysUser::getStatus, status));
    }
}