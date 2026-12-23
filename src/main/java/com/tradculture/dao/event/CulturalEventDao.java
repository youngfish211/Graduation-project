package com.tradculture.dao.event;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.event.CulturalEvent;
import java.util.List;

/**
 * 文化活动信息 数据访问接口。
 */
public interface CulturalEventDao extends BaseDao<CulturalEvent> {

    /**
     * 根据 category_id 查询列表。
     */
    List<CulturalEvent> listByCategoryId(Long categoryId);

    /**
     * 根据状态查询列表。
     */
    List<CulturalEvent> listByStatus(Integer status);
}