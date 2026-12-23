package com.tradculture.dao.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.sys.SysPermissionDao;
import com.tradculture.entity.sys.SysPermission;
import com.tradculture.mapper.sys.SysPermissionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 权限表 数据访问实现。
 */
@Repository
public class SysPermissionDaoImpl extends BaseDaoImpl<SysPermissionMapper, SysPermission> implements SysPermissionDao {

    /**
     * 根据 permission_code 查询单条记录。
     */
    @Override
    public SysPermission getByPermissionCode(String permissionCode) {
        return getOne(new LambdaQueryWrapper<SysPermission>()
                            .eq(SysPermission::getPermissionCode, permissionCode), false);
    }
}