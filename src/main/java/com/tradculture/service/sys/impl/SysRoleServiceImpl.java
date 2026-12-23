package com.tradculture.service.sys.impl;

import com.tradculture.dao.sys.SysRoleDao;
import com.tradculture.entity.sys.SysRole;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.sys.SysRoleService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 角色字典表 业务服务实现。
 */
@Service
public class SysRoleServiceImpl extends BaseServiceImpl<SysRoleDao, SysRole> implements SysRoleService {

    @Override
    public SysRole getByRoleCode(String roleCode) {
        return baseDao.getByRoleCode(roleCode);
    }

    @Override
    public List<SysRole> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}