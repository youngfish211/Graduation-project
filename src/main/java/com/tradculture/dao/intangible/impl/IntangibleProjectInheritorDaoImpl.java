package com.tradculture.dao.intangible.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.intangible.IntangibleProjectInheritorDao;
import com.tradculture.entity.intangible.IntangibleProjectInheritor;
import com.tradculture.mapper.intangible.IntangibleProjectInheritorMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 非遗项目与传承人多对多 数据访问实现。
 */
@Repository
public class IntangibleProjectInheritorDaoImpl extends BaseDaoImpl<IntangibleProjectInheritorMapper, IntangibleProjectInheritor> implements IntangibleProjectInheritorDao {

    /**
     * 根据 project_id 查询列表。
     */
    @Override
    public List<IntangibleProjectInheritor> listByProjectId(Long projectId) {
        return list(new LambdaQueryWrapper<IntangibleProjectInheritor>()
                            .eq(IntangibleProjectInheritor::getProjectId, projectId));
    }

    /**
     * 根据 inheritor_id 查询列表。
     */
    @Override
    public List<IntangibleProjectInheritor> listByInheritorId(Long inheritorId) {
        return list(new LambdaQueryWrapper<IntangibleProjectInheritor>()
                            .eq(IntangibleProjectInheritor::getInheritorId, inheritorId));
    }
}