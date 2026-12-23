package com.tradculture.mapper.community;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.community.ContentReport;
import org.apache.ibatis.annotations.Mapper;

/**
 * 举报及处理记录 Mapper（IO接口）。
 */
@Mapper
public interface ContentReportMapper extends BaseMapper<ContentReport> {
}
