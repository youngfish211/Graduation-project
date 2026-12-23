package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.ProductReviewMedia;
import java.util.List;

/**
 * 评价图片附件 数据访问接口。
 */
public interface ProductReviewMediaDao extends BaseDao<ProductReviewMedia> {

    /**
     * 根据 review_id 查询列表。
     */
    List<ProductReviewMedia> listByReviewId(Long reviewId);

    /**
     * 根据 file_id 查询列表。
     */
    List<ProductReviewMedia> listByFileId(Long fileId);
}