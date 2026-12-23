package com.tradculture.dao.sys;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.sys.SysConfig;
import java.util.List;

/**
 * 系统配置表 数据访问接口。
 */
public interface SysConfigDao extends BaseDao<SysConfig> {

    /**
     * 根据 config_key 查询单条记录。
     */
    SysConfig getByConfigKey(String configKey);

    /**
     * 根据状态查询列表。
     */
    List<SysConfig> listByStatus(Integer status);
}