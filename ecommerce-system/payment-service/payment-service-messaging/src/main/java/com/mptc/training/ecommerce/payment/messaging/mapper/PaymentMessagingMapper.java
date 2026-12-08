package com.mptc.training.ecommerce.payment.messaging.mapper;


import co.istad.rathpanha.ecommerce.payment.domain.dto.CreatePaymentCommand;
import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentCancelledEvent;
import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentCompletedEvent;
import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentFailedEvent;
import com.mptc.training.ecommerce.rocketmq.model.PaymentRequestModel;
import com.mptc.training.ecommerce.rocketmq.model.PaymentResponseModel;
import com.mptc.training.ecommerce.rocketmq.model.PaymentStatus;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")
public interface PaymentMessagingMapper {

    CreatePaymentCommand toCreatePaymentCommand(PaymentRequestModel paymentRequestModel);

    default PaymentResponseModel toPaymentResponseModel(PaymentCompletedEvent domainEvent) {
        return PaymentResponseModel.builder()
                .paymentId(domainEvent.getPayment().getId().value().toString())
                .orderId(domainEvent.getPayment().getOrderId().value().toString())
                .customerId(domainEvent.getPayment().getCustomerId().value().toString())
                .price(domainEvent.getPayment().getPrice().getAmount())
                .paymentStatus(PaymentStatus.valueOf(domainEvent.getPayment().getPaymentStatus().name()))
                .createdAt(domainEvent.getPayment().getCreatedAt().toInstant())
                .failureMessages(domainEvent.getFailureMessages())
                .build();
    }

    default PaymentResponseModel toPaymentResponseModel(PaymentCancelledEvent domainEvent) {
        return PaymentResponseModel.builder()
                .paymentId(domainEvent.getPayment().getId().value().toString())
                .orderId(domainEvent.getPayment().getOrderId().value().toString())
                .customerId(domainEvent.getPayment().getCustomerId().value().toString())
                .price(domainEvent.getPayment().getPrice().getAmount())
                .paymentStatus(PaymentStatus.valueOf(domainEvent.getPayment().getPaymentStatus().name()))
                .createdAt(domainEvent.getPayment().getCreatedAt().toInstant())
                .failureMessages(domainEvent.getFailureMessages())
                .build();
    }

    default PaymentResponseModel toPaymentResponseModel(PaymentFailedEvent domainEvent) {
        return PaymentResponseModel.builder()
                .paymentId(domainEvent.getPayment().getId().value().toString())
                .orderId(domainEvent.getPayment().getOrderId().value().toString())
                .customerId(domainEvent.getPayment().getCustomerId().value().toString())
                .price(domainEvent.getPayment().getPrice().getAmount())
                .paymentStatus(PaymentStatus.valueOf(domainEvent.getPayment().getPaymentStatus().name()))
                .createdAt(domainEvent.getPayment().getCreatedAt().toInstant())
                .failureMessages(domainEvent.getFailureMessages())
                .build();
    }

}