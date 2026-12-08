package co.istad.rathpanha.ecommerce.payment.domain.port.input.message;


import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentCompletedEvent;
import com.mptc.training.ecommerce.domain.event.publisher.DomainEventPublisher;

public interface PaymentCompletedMessagePublisher extends DomainEventPublisher<PaymentCompletedEvent> {
}