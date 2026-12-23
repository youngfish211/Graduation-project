package com.tradculture.mapper.museum;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.museum.MuseumExhibitionItem;
import org.apache.ibatis.annotations.Mapper;

/**
 * 展览与文物关联 Mapper（IO接口）。
 */
@Mapper
public interface MuseumExhibitionItemMapper extends BaseMapper<MuseumExhibitionItem> {
}
