package com.tradculture.service.expert;

import com.tradculture.entity.expert.ExpertApplicationFile;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 专家申请证明材料 业务服务接口。
 */
public interface ExpertApplicationFileService extends BaseService<ExpertApplicationFile> {

    /**
     * 根据 application_id 查询列表。
     */
    List<ExpertApplicationFile> listByApplicationId(Long applicationId);

    /**
     * 根据 file_id 查询列表。
     */
    List<ExpertApplicationFile> listByFileId(Long fileId);
}