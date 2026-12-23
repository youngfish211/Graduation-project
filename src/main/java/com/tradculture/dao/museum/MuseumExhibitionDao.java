package com.tradculture.dao.museum;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.museum.MuseumExhibition;
import java.util.List;

/**
 * 线上展览信息 数据访问接口。
 */
public interface MuseumExhibitionDao extends BaseDao<MuseumExhibition> {

    /**
     * 根据 cover_file_id 查询列表。
     */
    List<MuseumExhibition> listByCoverFileId(Long coverFileId);

    /**
     * 根据状态查询列表。
     */
    List<MuseumExhibition> listByStatus(Integer status);
}