package com.mptc.training.ecommerce.order.persistence.adapter;

import com.mptc.training.ecommerce.domain.valueobject.OrderId;
import com.mptc.training.ecommerce.domain.valueobject.OrderStatus;
import com.mptc.training.ecommerce.order.domain.entity.Order;
import com.mptc.training.ecommerce.order.domain.exception.OrderDomainException;
import com.mptc.training.ecommerce.order.domain.port.output.OrderRepository;
import com.mptc.training.ecommerce.order.persistence.entity.OrderEntity;
import com.mptc.training.ecommerce.order.persistence.mapper.OrderPersistenceMapper;
import com.mptc.training.ecommerce.order.persistence.repository.OrderJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {

    private final OrderJpaRepository orderJpaRepository;
    private final OrderPersistenceMapper orderPersistenceMapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<Order> findById(OrderId orderId) {
        return orderJpaRepository.findById(orderId.value())
                .map(orderPersistenceMapper::orderEntityToOrder);
    }

    @Override
    public void updatePaymentState(Order order, OrderStatus previousStatus) {
        int updated = orderJpaRepository.updatePaymentState(order.getId().value(), previousStatus,
                order.getOrderStatus(), orderPersistenceMapper.mapFailureMessages(order.getFailureMessages()));
        if (updated == 0) {
            throw new OrderDomainException("Order status changed concurrently: " + order.getId().value());
        }
    }

    @Override
    public Order saveOrder(Order order) {
        OrderEntity orderEntity = orderPersistenceMapper.orderToOrderEntity(order);

        // Back-references must be set before save: order is part of OrderItemEntity's composite id.
        orderEntity.getOrderAddress().setOrder(orderEntity);
        orderEntity.getItems().forEach(orderItemEntity -> orderItemEntity.setOrder(orderEntity));

        return orderPersistenceMapper.orderEntityToOrder(orderJpaRepository.save(orderEntity));
    }
}
