package com.tradculture.mapper.recognition;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recognition.RecognitionTask;
import org.apache.ibatis.annotations.Mapper;

/**
 * 图片识别请求任务 Mapper（IO接口）。
 */
@Mapper
public interface RecognitionTaskMapper extends BaseMapper<RecognitionTask> {
}
