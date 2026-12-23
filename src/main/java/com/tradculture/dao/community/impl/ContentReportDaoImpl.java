package com.tradculture.dao.community.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.community.ContentReportDao;
import com.tradculture.entity.community.ContentReport;
import com.tradculture.mapper.community.ContentReportMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 举报及处理记录 数据访问实现。
 */
@Repository
public class ContentReportDaoImpl extends BaseDaoImpl<ContentReportMapper, ContentReport> implements ContentReportDao {

    /**
     * 根据 reporter_id 查询列表。
     */
    @Override
    public List<ContentReport> listByReporterId(Long reporterId) {
        return list(new LambdaQueryWrapper<ContentReport>()
                            .eq(ContentReport::getReporterId, reporterId));
    }

    /**
     * 根据 handler_id 查询列表。
     */
    @Override
    public List<ContentReport> listByHandlerId(Long handlerId) {
        return list(new LambdaQueryWrapper<ContentReport>()
                            .eq(ContentReport::getHandlerId, handlerId));
    }

    /**
     * 根据目标类型和目标ID查询列表。
     */
    @Override
    public List<ContentReport> listByTarget(String targetType, Long targetId) {
        return list(new LambdaQueryWrapper<ContentReport>()
                            .eq(ContentReport::getTargetType, targetType)
                            .eq(ContentReport::getTargetId, targetId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<ContentReport> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<ContentReport>()
                            .eq(ContentReport::getStatus, status));
    }
}