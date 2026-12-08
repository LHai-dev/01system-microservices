package com.mptc.training.ecommerce.order.domain.port.output;

import com.mptc.training.ecommerce.domain.valueobject.OrderId;
import com.mptc.training.ecommerce.domain.valueobject.OrderStatus;
import com.mptc.training.ecommerce.order.domain.entity.Order;

import java.util.Optional;

public interface OrderRepository {

    Order saveOrder(Order order);

    Optional<Order> findById(OrderId orderId);

    void updatePaymentState(Order order, OrderStatus previousStatus);
}
