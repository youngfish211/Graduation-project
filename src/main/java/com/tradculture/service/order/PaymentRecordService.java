package com.tradculture.service.order;

import com.tradculture.entity.order.PaymentRecord;
import com.tradculture.service.BaseService;
import java.util.List;

/**
 * 支付流水，回调需验签与幂等 业务服务接口。
 */
public interface PaymentRecordService extends BaseService<PaymentRecord> {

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