package com.tradculture.dao.expert;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.expert.ExpertApplicationFile;
import java.util.List;

/**
 * 专家申请证明材料 数据访问接口。
 */
public interface ExpertApplicationFileDao extends BaseDao<ExpertApplicationFile> {

    /**
     * 根据 application_id 查询列表。
     */
    List<ExpertApplicationFile> listByApplicationId(Long applicationId);

    /**
     * 根据 file_id 查询列表。
     */
    List<ExpertApplicationFile> listByFileId(Long fileId);
}