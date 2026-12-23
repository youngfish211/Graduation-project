package com.tradculture.service.culture;

import com.tradculture.entity.culture.CultureMedia;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文化条目媒体附件 业务服务接口。
 */
public interface CultureMediaService extends BaseService<CultureMedia> {

    /**
     * 根据 resource_id 查询列表。
     */
    List<CultureMedia> listByResourceId(Long resourceId);

    /**
     * 根据 file_id 查询列表。
     */
    List<CultureMedia> listByFileId(Long fileId);
}