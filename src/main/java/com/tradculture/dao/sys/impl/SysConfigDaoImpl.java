package com.tradculture.dao.sys.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.sys.SysConfigDao;
import com.tradculture.entity.sys.SysConfig;
import com.tradculture.mapper.sys.SysConfigMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 系统配置表 数据访问实现。
 */
@Repository
public class SysConfigDaoImpl extends BaseDaoImpl<SysConfigMapper, SysConfig> implements SysConfigDao {

    /**
     * 根据 config_key 查询单条记录。
     */
    @Override
    public SysConfig getByConfigKey(String configKey) {
        return getOne(new LambdaQueryWrapper<SysConfig>()
                            .eq(SysConfig::getConfigKey, configKey), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<SysConfig> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<SysConfig>()
                            .eq(SysConfig::getStatus, status));
    }
}