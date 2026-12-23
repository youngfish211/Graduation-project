package com.tradculture.service.intangible;

import com.tradculture.entity.intangible.IntangibleProject;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 非遗项目主体信息 业务服务接口。
 */
public interface IntangibleProjectService extends BaseService<IntangibleProject> {

    /**
     * 根据 category_id 查询列表。
     */
    List<IntangibleProject> listByCategoryId(Long categoryId);

    /**
     * 根据 region_id 查询列表。
     */
    List<IntangibleProject> listByRegionId(Long regionId);

    /**
     * 根据 cover_file_id 查询列表。
     */
    List<IntangibleProject> listByCoverFileId(Long coverFileId);

    /**
     * 根据状态查询列表。
     */
    List<IntangibleProject> listByStatus(Integer status);
}