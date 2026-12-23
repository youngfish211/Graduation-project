package com.tradculture.service.sys;

import com.tradculture.entity.sys.SysConfig;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 系统配置表 业务服务接口。
 */
public interface SysConfigService extends BaseService<SysConfig> {

    /**
     * 根据 config_key 查询单条记录。
     */
    SysConfig getByConfigKey(String configKey);

    /**
     * 根据状态查询列表。
     */
    List<SysConfig> listByStatus(Integer status);
}