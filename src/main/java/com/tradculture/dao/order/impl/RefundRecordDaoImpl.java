package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.RefundRecordDao;
import com.tradculture.entity.order.RefundRecord;
import com.tradculture.mapper.order.RefundRecordMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 退款申请和退款结果 数据访问实现。
 */
@Repository
public class RefundRecordDaoImpl extends BaseDaoImpl<RefundRecordMapper, RefundRecord> implements RefundRecordDao {

    /**
     * 根据 order_id 查询列表。
     */
    @Override
    public List<RefundRecord> listByOrderId(Long orderId) {
        return list(new LambdaQueryWrapper<RefundRecord>()
                            .eq(RefundRecord::getOrderId, orderId));
    }

    /**
     * 根据 payment_id 查询列表。
     */
    @Override
    public List<RefundRecord> listByPaymentId(Long paymentId) {
        return list(new LambdaQueryWrapper<RefundRecord>()
                            .eq(RefundRecord::getPaymentId, paymentId));
    }

    /**
     * 根据 reviewer_id 查询列表。
     */
    @Override
    public List<RefundRecord> listByReviewerId(Long reviewerId) {
        return list(new LambdaQueryWrapper<RefundRecord>()
                            .eq(RefundRecord::getReviewerId, reviewerId));
    }

    /**
     * 根据 refund_no 查询单条记录。
     */
    @Override
    public RefundRecord getByRefundNo(String refundNo) {
        return getOne(new LambdaQueryWrapper<RefundRecord>()
                            .eq(RefundRecord::getRefundNo, refundNo), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<RefundRecord> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<RefundRecord>()
                            .eq(RefundRecord::getStatus, status));
    }
}