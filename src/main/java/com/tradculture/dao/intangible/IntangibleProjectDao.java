package com.tradculture.dao.intangible;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.intangible.IntangibleProject;
import java.util.List;

/**
 * 非遗项目主体信息 数据访问接口。
 */
public interface IntangibleProjectDao extends BaseDao<IntangibleProject> {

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