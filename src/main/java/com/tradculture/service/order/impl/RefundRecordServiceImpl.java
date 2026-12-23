package com.tradculture.service.order.impl;

import com.tradculture.dao.order.RefundRecordDao;
import com.tradculture.entity.order.RefundRecord;
import com.tradculture.service.impl.BaseServiceImpl;
import com.tradculture.service.order.RefundRecordService;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * 退款申请和退款结果 业务服务实现。
 */
@Service
public class RefundRecordServiceImpl extends BaseServiceImpl<RefundRecordDao, RefundRecord> implements RefundRecordService {

    @Override
    public List<RefundRecord> listByOrderId(Long orderId) {
        return baseDao.listByOrderId(orderId);
    }

    @Override
    public List<RefundRecord> listByPaymentId(Long paymentId) {
        return baseDao.listByPaymentId(paymentId);
    }

    @Override
    public List<RefundRecord> listByReviewerId(Long reviewerId) {
        return baseDao.listByReviewerId(reviewerId);
    }

    @Override
    public RefundRecord getByRefundNo(String refundNo) {
        return baseDao.getByRefundNo(refundNo);
    }

    @Override
    public List<RefundRecord> listByStatus(Integer status) {
        return baseDao.listByStatus(status);
    }
}