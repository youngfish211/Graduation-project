package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.ProductReviewMediaDao;
import com.tradculture.entity.order.ProductReviewMedia;
import com.tradculture.mapper.order.ProductReviewMediaMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 评价图片附件 数据访问实现。
 */
@Repository
public class ProductReviewMediaDaoImpl extends BaseDaoImpl<ProductReviewMediaMapper, ProductReviewMedia> implements ProductReviewMediaDao {

    /**
     * 根据 review_id 查询列表。
     */
    @Override
    public List<ProductReviewMedia> listByReviewId(Long reviewId) {
        return list(new LambdaQueryWrapper<ProductReviewMedia>()
                            .eq(ProductReviewMedia::getReviewId, reviewId));
    }

    /**
     * 根据 file_id 查询列表。
     */
    @Override
    public List<ProductReviewMedia> listByFileId(Long fileId) {
        return list(new LambdaQueryWrapper<ProductReviewMedia>()
                            .eq(ProductReviewMedia::getFileId, fileId));
    }
}