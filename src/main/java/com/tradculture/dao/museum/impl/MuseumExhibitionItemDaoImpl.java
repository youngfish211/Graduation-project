package com.tradculture.dao.museum.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.museum.MuseumExhibitionItemDao;
import com.tradculture.entity.museum.MuseumExhibitionItem;
import com.tradculture.mapper.museum.MuseumExhibitionItemMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 展览与文物关联 数据访问实现。
 */
@Repository
public class MuseumExhibitionItemDaoImpl extends BaseDaoImpl<MuseumExhibitionItemMapper, MuseumExhibitionItem> implements MuseumExhibitionItemDao {

    /**
     * 根据 exhibition_id 查询列表。
     */
    @Override
    public List<MuseumExhibitionItem> listByExhibitionId(Long exhibitionId) {
        return list(new LambdaQueryWrapper<MuseumExhibitionItem>()
                            .eq(MuseumExhibitionItem::getExhibitionId, exhibitionId));
    }

    /**
     * 根据 artifact_id 查询列表。
     */
    @Override
    public List<MuseumExhibitionItem> listByArtifactId(Long artifactId) {
        return list(new LambdaQueryWrapper<MuseumExhibitionItem>()
                            .eq(MuseumExhibitionItem::getArtifactId, artifactId));
    }
}