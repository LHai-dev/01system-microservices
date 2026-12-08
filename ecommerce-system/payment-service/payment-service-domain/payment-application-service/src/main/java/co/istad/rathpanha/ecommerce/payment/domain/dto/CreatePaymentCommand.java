package co.istad.rathpanha.ecommerce.payment.domain.dto;

import com.mptc.training.ecommerce.rocketmq.model.PaymentOrderStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record CreatePaymentCommand(
        UUID paymentId,
        UUID orderId,
        UUID customerId,
        BigDecimal price,
        PaymentOrderStatus paymentOrderStatus
) {
}
