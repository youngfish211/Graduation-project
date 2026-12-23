package com.tradculture.mapper.recognition;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recognition.RecognitionFeedback;
import org.apache.ibatis.annotations.Mapper;

/**
 * 识别反馈，人工审核后才可作为训练数据 Mapper（IO接口）。
 */
@Mapper
public interface RecognitionFeedbackMapper extends BaseMapper<RecognitionFeedback> {
}
