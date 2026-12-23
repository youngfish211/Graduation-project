package com.tradculture.dao.culture;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.culture.CultureMedia;
import java.util.List;

/**
 * 文化条目媒体附件 数据访问接口。
 */
public interface CultureMediaDao extends BaseDao<CultureMedia> {

    /**
     * 根据 resource_id 查询列表。
     */
    List<CultureMedia> listByResourceId(Long resourceId);

    /**
     * 根据 file_id 查询列表。
     */
    List<CultureMedia> listByFileId(Long fileId);
}