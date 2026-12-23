package com.tradculture.service.community.impl;

import com.tradculture.dao.community.ContentReportDao;
import com.tradculture.entity.community.ContentReport;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.community.ContentReportService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 举报及处理记录 业务服务实现。
 */
@Service
public class ContentReportServiceImpl extends BaseServiceImpl<ContentReportDao, ContentReport> implements ContentReportService {

    @Override
    public List<ContentReport> listByReporterId(Long reporterId) {
        return baseDao.listByReporterId(reporterId);
    }

    @Override
    public List<ContentReport> listByHandlerId(Long handlerId) {
        return baseDao.listByHandlerId(handlerId);
    }

    @Override
    public List<ContentReport> listByTarget(String targetType, Long targetId) {
        return baseDao.listByTarget(targetType, targetId);
    }

    @Override
    public List<ContentReport> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}