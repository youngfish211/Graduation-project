package com.tradculture.dao.message.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.message.PushPreferenceDao;
import com.tradculture.entity.message.PushPreference;
import com.tradculture.mapper.message.PushPreferenceMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 按商品/活动/文化资讯等类别管理推送偏好 数据访问实现。
 */
@Repository
public class PushPreferenceDaoImpl extends BaseDaoImpl<PushPreferenceMapper, PushPreference> implements PushPreferenceDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<PushPreference> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<PushPreference>()
                            .eq(PushPreference::getUserId, userId));
    }
}