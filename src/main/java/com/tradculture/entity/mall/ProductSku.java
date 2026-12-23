package com.tradculture.entity.mall;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.tradculture.entity.BaseEntity;
import java.math.BigDecimal;

/**
 * SKU规格、价格和库存，可售库存=stock-locked_stock
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("product_sku")
public class ProductSku extends BaseEntity {
    @TableId(type = IdType.AUTO)
    private Long id;

    private Long productId;

    private String skuCode;

    private String specJson;

    private BigDecimal salePrice;

    private BigDecimal marketPrice;

    private Integer stock;

    private Integer lockedStock;

    private Integer weightGram;

    private Integer status;
}