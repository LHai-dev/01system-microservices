package com.mptc.training.ecommerce.order.messaging.mapper;

import com.mptc.training.ecommerce.order.domain.dto.CancelOrderPaymentCommand;
import com.mptc.training.ecommerce.order.domain.dto.CompleteOrderPaymentCommand;
import com.mptc.training.ecommerce.rocketmq.model.PaymentResponseModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OrderMessagingMapper {

    CompleteOrderPaymentCommand paymentResponseModelToCompleteOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );

    CancelOrderPaymentCommand paymentResponseModelToCancelOrderPaymentCommand(
            PaymentResponseModel paymentResponseModel
    );
}