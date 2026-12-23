package com.tradculture.dao.community.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.community.CommunityPostMediaDao;
import com.tradculture.entity.community.CommunityPostMedia;
import com.tradculture.mapper.community.CommunityPostMediaMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 动态图片或视频附件 数据访问实现。
 */
@Repository
public class CommunityPostMediaDaoImpl extends BaseDaoImpl<CommunityPostMediaMapper, CommunityPostMedia> implements CommunityPostMediaDao {

    /**
     * 根据 post_id 查询列表。
     */
    @Override
    public List<CommunityPostMedia> listByPostId(Long postId) {
        return list(new LambdaQueryWrapper<CommunityPostMedia>()
                            .eq(CommunityPostMedia::getPostId, postId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @Override
    public List<CommunityPostMedia> listByFileId(Long fileId) {
        return list(new LambdaQueryWrapper<CommunityPostMedia>()
                            .eq(CommunityPostMedia::getFileId, fileId));
    }
}