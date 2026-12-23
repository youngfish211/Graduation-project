package com.tradculture.mapper.museum;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.museum.MuseumExhibition;
import org.apache.ibatis.annotations.Mapper;

/**
 * 线上展览信息 Mapper（IO接口）。
 */
@Mapper
public interface MuseumExhibitionMapper extends BaseMapper<MuseumExhibition> {
}
