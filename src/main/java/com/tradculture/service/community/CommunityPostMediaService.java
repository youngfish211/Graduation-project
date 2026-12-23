package com.tradculture.service.community;

import com.tradculture.entity.community.CommunityPostMedia;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 动态图片或视频附件 业务服务接口。
 */
public interface CommunityPostMediaService extends BaseService<CommunityPostMedia> {

    /**
     * 根据 post_id 查询列表。
     */
    List<CommunityPostMedia> listByPostId(Long postId);

    /**
     * 根据 file_id 查询列表。
     */
    List<CommunityPostMedia> listByFileId(Long fileId);
}