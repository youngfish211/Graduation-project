package com.tradculture.dao.order.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.dao.impl.BaseDaoImpl;
import com.tradculture.dao.order.PaymentRecordDao;
import com.tradculture.entity.order.PaymentRecord;
import com.tradculture.mapper.order.PaymentRecordMapper;
import java.util.List;
import org.springframework.stereotype.Repository;

/**
 * 支付流水，回调需验签与幂等 数据访问实现。
 */
@Repository
public class PaymentRecordDaoImpl extends BaseDaoImpl<PaymentRecordMapper, PaymentRecord> implements PaymentRecordDao {

    /**
     * 根据 order_id 查询列表。
     */
    @Override
    public List<PaymentRecord> listByOrderId(Long orderId) {
        return list(new LambdaQueryWrapper<PaymentRecord>()
                            .eq(PaymentRecord::getOrderId, orderId));
    }

    /**
     * 根据 payment_no 查询单条记录。
     */
    @Override
    public PaymentRecord getByPaymentNo(String paymentNo) {
        return getOne(new LambdaQueryWrapper<PaymentRecord>()
                            .eq(PaymentRecord::getPaymentNo, paymentNo), false);
    }

    /**
     * 根据状态查询列表。
     */
    @Override
    public List<PaymentRecord> listByStatus(Integer status) {
        return list(new LambdaQueryWrapper<PaymentRecord>()
                            .eq(PaymentRecord::getStatus, status));
    }
}