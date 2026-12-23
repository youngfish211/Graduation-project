package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.PaymentRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 支付流水，回调需验签与幂等 Mapper（IO接口）。
 */
@Mapper
public interface PaymentRecordMapper extends BaseMapper<PaymentRecord> {
}
