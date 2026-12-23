package com.tradculture.dao.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.sys.SysUserRoleDao;
import com.tradculture.entity.sys.SysUserRole;
import com.tradculture.mapper.sys.SysUserRoleMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 用户与角色多对多 数据访问实现。
 */
@Repository
public class SysUserRoleDaoImpl extends BaseDaoImpl<SysUserRoleMapper, SysUserRole> implements SysUserRoleDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<SysUserRole> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<SysUserRole>()
                            .eq(SysUserRole::getUserId, userId));
    }

    /**
     * 根据 role_id 查询列表。
     */
    @Override
    public List<SysUserRole> listByRoleId(Long roleId) {
        return list(new LambdaQueryWrapper<SysUserRole>()
                            .eq(SysUserRole::getRoleId, roleId));
    }
}