package com.tradculture.service.event;

import com.tradculture.entity.event.CulturalEvent;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 文化活动信息 业务服务接口。
 */
public interface CulturalEventService extends BaseService<CulturalEvent> {

    /**
     * 根据 category_id 查询列表。
     */
    List<CulturalEvent> listByCategoryId(Long categoryId);

    /**
     * 根据状态查询列表。
     */
    List<CulturalEvent> listByStatus(Integer status);
}