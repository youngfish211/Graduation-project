package com.tradculture.dao.intangible.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.intangible.IntangibleProjectDao;
import com.tradculture.entity.intangible.IntangibleProject;
import com.tradculture.mapper.intangible.IntangibleProjectMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 非遗项目主体信息 数据访问实现。
 */
@Repository
public class IntangibleProjectDaoImpl extends BaseDaoImpl<IntangibleProjectMapper, IntangibleProject> implements IntangibleProjectDao {

    /**
     * 根据 category_id 查询列表。
     */
    @Override
    public List<IntangibleProject> listByCategoryId(Long categoryId) {
        return list(new LambdaQueryWrapper<IntangibleProject>()
                            .eq(IntangibleProject::getCategoryId, categoryId));
    }

    /**
     * 根据 region_id 查询列表。
     */
    @Override
    public List<IntangibleProject> listByRegionId(Long regionId) {
        return list(new LambdaQueryWrapper<IntangibleProject>()
                            .eq(IntangibleProject::getRegionId, regionId));
    }

    /**
     * 根据 cover_file_id 查询列表。
     */
    @Override
    public List<IntangibleProject> listByCoverFileId(Long coverFileId) {
        return list(new LambdaQueryWrapper<IntangibleProject>()
                            .eq(IntangibleProject::getCoverFileId, coverFileId));
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<IntangibleProject> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<IntangibleProject>()
                            .eq(IntangibleProject::getStatus, status));
    }
}