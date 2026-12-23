package com.tradculture.service.museum;

import com.tradculture.entity.museum.MuseumExhibition;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 线上展览信息 业务服务接口。
 */
public interface MuseumExhibitionService extends BaseService<MuseumExhibition> {

    /**
     * 根据 cover_file_id 查询列表。
     */
    List<MuseumExhibition> listByCoverFileId(Long coverFileId);

    /**
     * 根据状态查询列表。
     */
    List<MuseumExhibition> listByStatus(Integer status);
}