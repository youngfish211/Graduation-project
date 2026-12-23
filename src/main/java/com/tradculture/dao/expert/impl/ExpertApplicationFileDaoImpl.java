package com.tradculture.dao.expert.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.expert.ExpertApplicationFileDao;
import com.tradculture.entity.expert.ExpertApplicationFile;
import com.tradculture.mapper.expert.ExpertApplicationFileMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 专家申请证明材料 数据访问实现。
 */
@Repository
public class ExpertApplicationFileDaoImpl extends BaseDaoImpl<ExpertApplicationFileMapper, ExpertApplicationFile> implements ExpertApplicationFileDao {

    /**
     * 根据 application_id 查询列表。
     */
    @Override
    public List<ExpertApplicationFile> listByApplicationId(Long applicationId) {
        return list(new LambdaQueryWrapper<ExpertApplicationFile>()
                            .eq(ExpertApplicationFile::getApplicationId, applicationId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @Override
    public List<ExpertApplicationFile> listByFileId(Long fileId) {
        return list(new LambdaQueryWrapper<ExpertApplicationFile>()
                            .eq(ExpertApplicationFile::getFileId, fileId));
    }
}