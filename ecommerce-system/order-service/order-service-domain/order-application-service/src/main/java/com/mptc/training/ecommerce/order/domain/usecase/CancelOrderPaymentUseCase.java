package com.mptc.training.ecommerce.order.domain.usecase;

import com.mptc.training.ecommerce.domain.valueobject.OrderId;
import com.mptc.training.ecommerce.domain.valueobject.OrderStatus;
import com.mptc.training.ecommerce.order.domain.dto.CancelOrderPaymentCommand;
import com.mptc.training.ecommerce.order.domain.entity.Order;
import com.mptc.training.ecommerce.order.domain.exception.OrderDomainException;
import com.mptc.training.ecommerce.order.domain.port.output.OrderRepository;
import com.mptc.training.ecommerce.order.domain.service.OrderDomainService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class CancelOrderPaymentUseCase {

    private final OrderRepository orderRepository;
    private final OrderDomainService orderDomainService;

    public void execute(CancelOrderPaymentCommand command) {
        OrderId orderId = new OrderId(UUID.fromString(command.orderId()));
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderDomainException("Order could not be found: " + orderId.value()));
        OrderStatus previousStatus = order.getOrderStatus();
        if (previousStatus == OrderStatus.CANCELLED) {
            return;
        }

        orderDomainService.cancelOrder(order, command.failureMessages());
        orderRepository.updatePaymentState(order, previousStatus);
    }
}
