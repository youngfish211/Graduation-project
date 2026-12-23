package com.tradculture.service.intangible.impl;

import com.tradculture.dao.intangible.IntangibleProjectInheritorDao;
import com.tradculture.entity.intangible.IntangibleProjectInheritor;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.intangible.IntangibleProjectInheritorService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 非遗项目与传承人多对多 业务服务实现。
 */
@Service
public class IntangibleProjectInheritorServiceImpl extends BaseServiceImpl<IntangibleProjectInheritorDao, IntangibleProjectInheritor> implements IntangibleProjectInheritorService {

    @Override
    public List<IntangibleProjectInheritor> listByProjectId(Long projectId) {
        return baseDao.listByProjectId(projectId);
    }

    @Override
    public List<IntangibleProjectInheritor> listByInheritorId(Long inheritorId) {
        return baseDao.listByInheritorId(inheritorId);
    }
}