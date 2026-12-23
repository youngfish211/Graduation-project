package com.tradculture.mapper.culture;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.culture.CultureTag;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文化主题/地域/技艺标签 Mapper（IO接口）。
 */
@Mapper
public interface CultureTagMapper extends BaseMapper<CultureTag> {
}
