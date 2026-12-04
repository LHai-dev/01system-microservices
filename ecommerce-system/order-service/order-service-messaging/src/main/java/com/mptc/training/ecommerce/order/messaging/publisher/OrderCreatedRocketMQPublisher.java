package com.mptc.training.ecommerce.order.messaging.publisher;

import com.mptc.training.ecommerce.order.domain.event.OrderCreatedEvent;
import com.mptc.training.ecommerce.order.domain.port.output.publisher.OrderCreatedMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedRocketMQPublisher implements OrderCreatedMessage {
    @Override
    public void publish(OrderCreatedEvent domainEvent) {

        log.debug("event created{}", domainEvent.toString());

    }
}
