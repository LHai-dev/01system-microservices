package com.mptc.training.ecommerce.order.domain.port.output.publisher;

import com.mptc.training.ecommerce.domain.event.publisher.DomainEventPublisher;
import com.mptc.training.ecommerce.order.domain.event.OrderCreatedEvent;

public interface OrderCreatedMessagePublisher
        extends DomainEventPublisher<OrderCreatedEvent> {

}