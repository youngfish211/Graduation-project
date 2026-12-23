package com.tradculture.service.museum.impl;

import com.tradculture.dao.museum.MuseumExhibitionDao;
import com.tradculture.entity.museum.MuseumExhibition;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.museum.MuseumExhibitionService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 线上展览信息 业务服务实现。
 */
@Service
public class MuseumExhibitionServiceImpl extends BaseServiceImpl<MuseumExhibitionDao, MuseumExhibition> implements MuseumExhibitionService {

    @Override
    public List<MuseumExhibition> listByCoverFileId(Long coverFileId) {
        return baseDao.listByCoverFileId(coverFileId);
    }

    @Override
    public List<MuseumExhibition> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}