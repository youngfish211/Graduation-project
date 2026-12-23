package com.tradculture.service.sys.impl;

import com.tradculture.dao.sys.SysConfigDao;
import com.tradculture.entity.sys.SysConfig;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.sys.SysConfigService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 系统配置表 业务服务实现。
 */
@Service
public class SysConfigServiceImpl extends BaseServiceImpl<SysConfigDao, SysConfig> implements SysConfigService {

    @Override
    public SysConfig getByConfigKey(String configKey) {
        return baseDao.getByConfigKey(configKey);
    }

    @Override
    public List<SysConfig> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}