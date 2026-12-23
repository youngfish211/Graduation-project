package com.tradculture.service.museum;

import com.tradculture.entity.museum.MuseumExhibitionItem;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 展览与文物关联 业务服务接口。
 */
public interface MuseumExhibitionItemService extends BaseService<MuseumExhibitionItem> {

    /**
     * 根据 exhibition_id 查询列表。
     */
    List<MuseumExhibitionItem> listByExhibitionId(Long exhibitionId);

    /**
     * 根据 artifact_id 查询列表。
     */
    List<MuseumExhibitionItem> listByArtifactId(Long artifactId);
}