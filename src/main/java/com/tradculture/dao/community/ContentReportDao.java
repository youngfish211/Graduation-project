package com.tradculture.dao.community;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.community.ContentReport;
import java.util.List;

/**
 * 举报及处理记录 数据访问接口。
 */
public interface ContentReportDao extends BaseDao<ContentReport> {

    /**
     * 根据 reporter_id 查询列表。
     */
    List<ContentReport> listByReporterId(Long reporterId);

    /**
     * 根据 handler_id 查询列表。
     */
    List<ContentReport> listByHandlerId(Long handlerId);

    /**
     * 根据目标类型和目标ID查询列表。
     */
    List<ContentReport> listByTarget(String targetType, Long targetId);

    /**
     * 根据状态查询列表。
     */
    List<ContentReport> listByStatus(Integer status);
}