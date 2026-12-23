package com.tradculture.dao.community;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.community.CommunityPostMedia;
import java.util.List;

/**
 * 动态图片或视频附件 数据访问接口。
 */
public interface CommunityPostMediaDao extends BaseDao<CommunityPostMedia> {

    /**
     * 根据 post_id 查询列表。
     */
    List<CommunityPostMedia> listByPostId(Long postId);

    /**
     * 根据 file_id 查询列表。
     */
    List<CommunityPostMedia> listByFileId(Long fileId);
}