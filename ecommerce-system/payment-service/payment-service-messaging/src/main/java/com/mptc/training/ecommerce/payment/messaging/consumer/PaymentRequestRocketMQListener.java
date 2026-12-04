package com.mptc.training.ecommerce.payment.messaging.consumer;


import com.mptc.training.ecommerce.rocketmq.consumer.RocketMQConsumer;
import com.mptc.training.ecommerce.rocketmq.model.PaymentOrderStatus;
import com.mptc.training.ecommerce.rocketmq.model.PaymentRequestModel;
import lombok.extern.slf4j.Slf4j;
import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import tools.jackson.databind.json.JsonMapper;

@RocketMQMessageListener(
        topic = "ecommerce_order",
        consumerGroup = "${spring.application.name}-group"
)
@Slf4j
@Component
public class PaymentRequestRocketMQListener extends RocketMQConsumer<PaymentRequestModel> {
    protected PaymentRequestRocketMQListener(JsonMapper jsonMapper) {
        super(jsonMapper);
    }

    @Override
    protected void handle(Message<PaymentRequestModel> message) {
        PaymentRequestModel paymentRequestModel = message.getPayload();
        log.info("Received payment request: {}", paymentRequestModel);

        if (paymentRequestModel.paymentOrderStatus() == PaymentOrderStatus.PENDING) {
            log.info("Start completePayment with orderId: {}", paymentRequestModel.orderId());
            // TODO: start completePayment
        } else if (paymentRequestModel.paymentOrderStatus() == PaymentOrderStatus.CANCELLED) {
            log.info("Start cancelPayment with orderId: {}", paymentRequestModel.orderId());
            // TODO: start cancelPayment
        }
    }
}