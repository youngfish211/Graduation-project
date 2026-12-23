package com.tradculture.dao.recognition.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.recognition.RecognitionModelVersionDao;
import com.tradculture.entity.recognition.RecognitionModelVersion;
import com.tradculture.mapper.recognition.RecognitionModelVersionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 识别模型版本登记 数据访问实现。
 */
@Repository
public class RecognitionModelVersionDaoImpl extends BaseDaoImpl<RecognitionModelVersionMapper, RecognitionModelVersion> implements RecognitionModelVersionDao {

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<RecognitionModelVersion> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<RecognitionModelVersion>()
                            .eq(RecognitionModelVersion::getStatus, status));
    }
}