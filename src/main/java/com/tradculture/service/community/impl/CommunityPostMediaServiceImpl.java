package com.tradculture.service.community.impl;

import com.tradculture.dao.community.CommunityPostMediaDao;
import com.tradculture.entity.community.CommunityPostMedia;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.community.CommunityPostMediaService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 动态图片或视频附件 业务服务实现。
 */
@Service
public class CommunityPostMediaServiceImpl extends BaseServiceImpl<CommunityPostMediaDao, CommunityPostMedia> implements CommunityPostMediaService {

    @Override
    public List<CommunityPostMedia> listByPostId(Long postId) {
        return baseDao.listByPostId(postId);
    }

    @Override
    public List<CommunityPostMedia> listByFileId(Long fileId) {
        return baseDao.listByFileId(fileId);
    }
}