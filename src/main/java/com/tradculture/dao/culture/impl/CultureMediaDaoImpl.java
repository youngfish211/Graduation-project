package com.tradculture.dao.culture.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.culture.CultureMediaDao;
import com.tradculture.entity.culture.CultureMedia;
import com.tradculture.mapper.culture.CultureMediaMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 文化条目媒体附件 数据访问实现。
 */
@Repository
public class CultureMediaDaoImpl extends BaseDaoImpl<CultureMediaMapper, CultureMedia> implements CultureMediaDao {

    /**
     * 根据 resource_id 查询列表。
     */
    @Override
    public List<CultureMedia> listByResourceId(Long resourceId) {
        return list(new LambdaQueryWrapper<CultureMedia>()
                            .eq(CultureMedia::getResourceId, resourceId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @Override
    public List<CultureMedia> listByFileId(Long fileId) {
        return list(new LambdaQueryWrapper<CultureMedia>()
                            .eq(CultureMedia::getFileId, fileId));
    }
}