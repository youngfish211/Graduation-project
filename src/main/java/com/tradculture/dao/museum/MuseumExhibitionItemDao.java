package com.tradculture.dao.museum;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.museum.MuseumExhibitionItem;
import java.util.List;

/**
 * 展览与文物关联 数据访问接口。
 */
public interface MuseumExhibitionItemDao extends BaseDao<MuseumExhibitionItem> {

    /**
     * 根据 exhibition_id 查询列表。
     */
    List<MuseumExhibitionItem> listByExhibitionId(Long exhibitionId);

    /**
     * 根据 artifact_id 查询列表。
     */
    List<MuseumExhibitionItem> listByArtifactId(Long artifactId);
}