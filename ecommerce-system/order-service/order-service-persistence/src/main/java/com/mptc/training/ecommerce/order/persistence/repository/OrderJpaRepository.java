package com.mptc.training.ecommerce.order.persistence.repository;

import com.mptc.training.ecommerce.order.persistence.entity.OrderEntity;
import com.mptc.training.ecommerce.domain.valueobject.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

public interface OrderJpaRepository extends JpaRepository<OrderEntity, UUID> {

    @Transactional
    @Modifying
    @Query("""
            update OrderEntity o
            set o.orderStatus = :status, o.failureMessages = :failureMessages
            where o.id = :id and o.orderStatus = :previousStatus
            """)
    int updatePaymentState(UUID id, OrderStatus previousStatus, OrderStatus status, String failureMessages);
}
