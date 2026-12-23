package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.RefundRecord;
import java.util.List;

/**
 * 退款申请和退款结果 数据访问接口。
 */
public interface RefundRecordDao extends BaseDao<RefundRecord> {

    /**
     * 根据 order_id 查询列表。
     */
    List<RefundRecord> listByOrderId(Long orderId);

    /**
     * 根据 payment_id 查询列表。
     */
    List<RefundRecord> listByPaymentId(Long paymentId);

    /**
     * 根据 reviewer_id 查询列表。
     */
    List<RefundRecord> listByReviewerId(Long reviewerId);

    /**
     * 根据 refund_no 查询单条记录。
     */
    RefundRecord getByRefundNo(String refundNo);

    /**
     * 根据状态查询列表。
     */
    List<RefundRecord> listByStatus(Integer status);
}