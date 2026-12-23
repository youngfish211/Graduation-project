package com.tradculture.service.museum.impl;

import com.tradculture.dao.museum.MuseumExhibitionItemDao;
import com.tradculture.entity.museum.MuseumExhibitionItem;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.museum.MuseumExhibitionItemService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 展览与文物关联 业务服务实现。
 */
@Service
public class MuseumExhibitionItemServiceImpl extends BaseServiceImpl<MuseumExhibitionItemDao, MuseumExhibitionItem> implements MuseumExhibitionItemService {

    @Override
    public List<MuseumExhibitionItem> listByExhibitionId(Long exhibitionId) {
        return baseDao.listByExhibitionId(exhibitionId);
    }

    @Override
    public List<MuseumExhibitionItem> listByArtifactId(Long artifactId) {
        return baseDao.listByArtifactId(artifactId);
    }
}