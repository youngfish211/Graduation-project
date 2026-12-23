package com.tradculture.service.order;

import com.tradculture.entity.order.ProductReviewMedia;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 评价图片附件 业务服务接口。
 */
public interface ProductReviewMediaService extends BaseService<ProductReviewMedia> {

    /**
     * 根据 review_id 查询列表。
     */
    List<ProductReviewMedia> listByReviewId(Long reviewId);

    /**
     * 根据 file_id 查询列表。
     */
    List<ProductReviewMedia> listByFileId(Long fileId);
}