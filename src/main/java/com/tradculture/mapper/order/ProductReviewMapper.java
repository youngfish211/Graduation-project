package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.ProductReview;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品评价，关联已完成订单明细 Mapper（IO接口）。
 */
@Mapper
public interface ProductReviewMapper extends BaseMapper<ProductReview> {
}
