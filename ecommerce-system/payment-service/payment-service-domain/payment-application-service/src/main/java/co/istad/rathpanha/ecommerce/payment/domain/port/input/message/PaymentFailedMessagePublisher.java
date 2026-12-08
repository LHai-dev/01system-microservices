package co.istad.rathpanha.ecommerce.payment.domain.port.input.message;

import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentFailedEvent;
import com.mptc.training.ecommerce.domain.event.publisher.DomainEventPublisher;

public interface PaymentFailedMessagePublisher extends DomainEventPublisher<PaymentFailedEvent> {
}