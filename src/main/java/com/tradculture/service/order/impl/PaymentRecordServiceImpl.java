package com.tradculture.service.order.impl;

import com.tradculture.dao.order.PaymentRecordDao;
import com.tradculture.entity.order.PaymentRecord;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.PaymentRecordService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 支付流水，回调需验签与幂等 业务服务实现。
 */
@Service
public class PaymentRecordServiceImpl extends BaseServiceImpl<PaymentRecordDao, PaymentRecord> implements PaymentRecordService {

    @Override
    public List<PaymentRecord> listByOrderId(Long orderId) {
        return baseDao.listByOrderId(orderId);
    }

    @Override
    public PaymentRecord getByPaymentNo(String paymentNo) {
        return baseDao.getByPaymentNo(paymentNo);
    }

    @Override
    public List<PaymentRecord> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}