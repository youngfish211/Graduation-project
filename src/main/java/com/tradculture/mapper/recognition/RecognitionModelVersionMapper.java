package com.tradculture.mapper.recognition;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recognition.RecognitionModelVersion;
import org.apache.ibatis.annotations.Mapper;

/**
 * 识别模型版本登记 Mapper（IO接口）。
 */
@Mapper
public interface RecognitionModelVersionMapper extends BaseMapper<RecognitionModelVersion> {
}
