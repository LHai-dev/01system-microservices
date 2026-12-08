package com.mptc.training.ecommerce.order.domain.usecase;

import com.mptc.training.ecommerce.domain.valueobject.OrderId;
import com.mptc.training.ecommerce.domain.valueobject.OrderStatus;
import com.mptc.training.ecommerce.order.domain.dto.CompleteOrderPaymentCommand;
import com.mptc.training.ecommerce.order.domain.entity.Order;
import com.mptc.training.ecommerce.order.domain.event.OrderPaidEvent;
import com.mptc.training.ecommerce.order.domain.exception.OrderDomainException;
import com.mptc.training.ecommerce.order.domain.port.output.OrderRepository;
import com.mptc.training.ecommerce.order.domain.service.OrderDomainService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@Slf4j
@RequiredArgsConstructor
public class CompleteOrderPaymentUseCase {

    private final OrderRepository orderRepository;
    private final OrderDomainService orderDomainService;

    public void execute(CompleteOrderPaymentCommand completeOrderPaymentCommand) {
        Order order = orderRepository.findById(new OrderId(UUID.fromString(completeOrderPaymentCommand.orderId())))
                .orElseThrow(() -> new OrderDomainException("Order could not be found!"));
        OrderStatus previousStatus = order.getOrderStatus();
        if (previousStatus == OrderStatus.PAID || previousStatus == OrderStatus.APPROVED
                || previousStatus == OrderStatus.CANCELLING) {
            return;
        }

        OrderPaidEvent orderPaidEvent = orderDomainService.payOrder(order);
        orderRepository.updatePaymentState(order, previousStatus);
        log.info("Order paid event: {}", orderPaidEvent);
    }

}
