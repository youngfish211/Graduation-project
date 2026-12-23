package com.tradculture.mapper.recognition;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.recognition.RecognitionCandidate;
import org.apache.ibatis.annotations.Mapper;

/**
 * 识别任务候选文物结果 Mapper（IO接口）。
 */
@Mapper
public interface RecognitionCandidateMapper extends BaseMapper<RecognitionCandidate> {
}
