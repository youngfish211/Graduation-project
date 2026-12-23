package com.tradculture.dao.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.sys.SysRoleDao;
import com.tradculture.entity.sys.SysRole;
import com.tradculture.mapper.sys.SysRoleMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 角色字典表 数据访问实现。
 */
@Repository
public class SysRoleDaoImpl extends BaseDaoImpl<SysRoleMapper, SysRole> implements SysRoleDao {

    /**
     * 根据 role_code 查询单条记录。
     */
    @Override
    public SysRole getByRoleCode(String roleCode) {
        return getOne(new LambdaQueryWrapper<SysRole>()
                            .eq(SysRole::getRoleCode, roleCode), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<SysRole> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<SysRole>()
                            .eq(SysRole::getStatus, status));
    }
}