package com.tradculture.dao.order;

import com.tradculture.dao.BaseDao;
import com.tradculture.entity.order.PaymentRecord;
import java.util.List;

/**
 * 支付流水，回调需验签与幂等 数据访问接口。
 */
public interface PaymentRecordDao extends BaseDao<PaymentRecord> {

    /**
     * 根据 order_id 查询列表。
     */
    List<PaymentRecord> listByOrderId(Long orderId);

    /**
     * 根据 payment_no 查询单条记录。
     */
    PaymentRecord getByPaymentNo(String paymentNo);

    /**
     * 根据状态查询列表。
     */
    List<PaymentRecord> listByStatus(Integer status);
}