package com.tradculture.dao.museum.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.museum.MuseumExhibitionDao;
import com.tradculture.entity.museum.MuseumExhibition;
import com.tradculture.mapper.museum.MuseumExhibitionMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 线上展览信息 数据访问实现。
 */
@Repository
public class MuseumExhibitionDaoImpl extends BaseDaoImpl<MuseumExhibitionMapper, MuseumExhibition> implements MuseumExhibitionDao {

    /**
     * 根据 cover_file_id 查询列表。
     */
    @Override
    public List<MuseumExhibition> listByCoverFileId(Long coverFileId) {
        return list(new LambdaQueryWrapper<MuseumExhibition>()
                            .eq(MuseumExhibition::getCoverFileId, coverFileId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<MuseumExhibition> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<MuseumExhibition>()
                            .eq(MuseumExhibition::getStatus, status));
    }
}