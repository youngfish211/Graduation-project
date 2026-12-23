package com.tradculture.mapper.order;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.tradculture.entity.order.RefundRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 退款申请和退款结果 Mapper（IO接口）。
 */
@Mapper
public interface RefundRecordMapper extends BaseMapper<RefundRecord> {
}
