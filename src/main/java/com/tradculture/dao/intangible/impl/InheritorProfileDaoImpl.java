package com.tradculture.dao.intangible.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.intangible.InheritorProfileDao;
import com.tradculture.entity.intangible.InheritorProfile;
import com.tradculture.mapper.intangible.InheritorProfileMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 传承人公开资料 数据访问实现。
 */
@Repository
public class InheritorProfileDaoImpl extends BaseDaoImpl<InheritorProfileMapper, InheritorProfile> implements InheritorProfileDao {

    /**
     * 根据 user_id 查询列表。
     */
    @Override
    public List<InheritorProfile> listByUserId(Long userId) {
        return list(new LambdaQueryWrapper<InheritorProfile>()
                            .eq(InheritorProfile::getUserId, userId));
    }
}