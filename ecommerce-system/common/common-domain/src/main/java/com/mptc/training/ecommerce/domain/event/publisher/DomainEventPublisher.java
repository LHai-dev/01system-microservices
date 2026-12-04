package com.mptc.training.ecommerce.domain.event.publisher;

import com.mptc.training.ecommerce.domain.event.DomainEvent;

public interface DomainEventPublisher<T extends DomainEvent> {
    void publish(T domainEvent);
}
