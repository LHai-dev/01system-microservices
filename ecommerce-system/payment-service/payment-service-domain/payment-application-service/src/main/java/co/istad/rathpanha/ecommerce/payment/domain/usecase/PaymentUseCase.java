package co.istad.rathpanha.ecommerce.payment.domain.usecase;

import co.istad.rathpanha.ecommerce.payment.domain.dto.CreatePaymentCommand;
import co.istad.rathpanha.ecommerce.payment.domain.entity.CreditEntry;
import co.istad.rathpanha.ecommerce.payment.domain.entity.CreditHistory;
import co.istad.rathpanha.ecommerce.payment.domain.entity.Payment;
import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentCancelledEvent;
import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentCompletedEvent;
import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentEvent;
import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentFailedEvent;
import co.istad.rathpanha.ecommerce.payment.domain.exception.PaymentDomainException;
import co.istad.rathpanha.ecommerce.payment.domain.mapper.PaymentDomainMapper;
import co.istad.rathpanha.ecommerce.payment.domain.port.input.message.PaymentCancelledMessagePublisher;
import co.istad.rathpanha.ecommerce.payment.domain.port.input.message.PaymentCompletedMessagePublisher;
import co.istad.rathpanha.ecommerce.payment.domain.port.input.message.PaymentFailedMessagePublisher;
import co.istad.rathpanha.ecommerce.payment.domain.port.input.message.PaymentRequestMessageListener;
import co.istad.rathpanha.ecommerce.payment.domain.port.output.repository.CreditEntryRepository;
import co.istad.rathpanha.ecommerce.payment.domain.port.output.repository.CreditHistoryRepository;
import co.istad.rathpanha.ecommerce.payment.domain.port.output.repository.PaymentRepository;
import co.istad.rathpanha.ecommerce.payment.domain.service.PaymentDomainService;
import com.mptc.training.ecommerce.domain.valueobject.PaymentStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PaymentUseCase implements PaymentRequestMessageListener {

    private final PaymentDomainService paymentDomainService;
    private final PaymentDomainMapper paymentDomainMapper;
    private final CreditHistoryRepository creditHistoryRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentCompletedMessagePublisher paymentCompletedMessagePublisher;
    private final PaymentCancelledMessagePublisher paymentCancelledMessagePublisher;
    private final PaymentFailedMessagePublisher paymentFailedMessagePublisher;
    private final CreditEntryRepository creditEntryRepository;
    private final TransactionTemplate transactionTemplate;

    @Override
    public void completePayment(CreatePaymentCommand command) {
        PaymentEvent event = transactionTemplate.execute(transaction -> {
            Payment payment = paymentDomainMapper.createPaymentCommandToPayment(command);
            CreditEntry creditEntry = creditEntryRepository.findByCustomerId(payment.getCustomerId()).orElse(null);

            return paymentRepository.findByOrderId(command.orderId())
                    .map(this::savedPaymentEvent)
                    .orElseGet(() -> {
                        if (creditEntry == null) {
                            payment.initializePayment();
                            payment.updateStatus(PaymentStatus.FAILED);
                            paymentRepository.save(payment);
                            return new PaymentFailedEvent(payment, payment.getCreatedAt(),
                                    List.of("Credit entry not found for customer"));
                        }

                        List<CreditHistory> history = creditHistory(payment);
                        var failures = new ArrayList<String>();
                        PaymentEvent result = paymentDomainService.validateAndInitiatePayment(
                                payment, creditEntry, history, failures);
                        savePayment(result, creditEntry, history);
                        return result;
                    });
        });
        publish(event);
    }

    @Override
    public void cancelPayment(CreatePaymentCommand command) {
        PaymentEvent event = transactionTemplate.execute(transaction -> {
            CreditEntry creditEntry = creditEntryRepository.findByCustomerId(
                    paymentDomainMapper.createPaymentCommandToPayment(command).getCustomerId()).orElse(null);
            Payment payment = paymentRepository.findByOrderId(command.orderId())
                    .orElseThrow(() -> new PaymentDomainException("Payment not found for orderId: " + command.orderId()));
            if (!payment.getCustomerId().value().equals(command.customerId())) {
                throw new PaymentDomainException("Payment customer does not match cancellation request");
            }
            if (payment.getPaymentStatus() != PaymentStatus.COMPLETED) {
                return savedPaymentEvent(payment);
            }
            if (creditEntry == null) {
                throw new PaymentDomainException("Credit entry not found for customer");
            }

            List<CreditHistory> history = creditHistory(payment);
            PaymentEvent result = paymentDomainService.validateAndCancelPayment(
                    payment, creditEntry, history, new ArrayList<>());
            savePayment(result, creditEntry, history);
            return result;
        });
        publish(event);
    }

    private List<CreditHistory> creditHistory(Payment payment) {
        return new ArrayList<>(creditHistoryRepository.findByCustomerId(payment.getCustomerId()).orElseGet(List::of));
    }

    private void savePayment(PaymentEvent event, CreditEntry creditEntry, List<CreditHistory> history) {
        paymentRepository.save(event.getPayment());
        if (!(event instanceof PaymentFailedEvent)) {
            creditEntryRepository.save(creditEntry);
            creditHistoryRepository.save(history.getLast());
        }
    }

    private PaymentEvent savedPaymentEvent(Payment payment) {
        return switch (payment.getPaymentStatus()) {
            case COMPLETED -> new PaymentCompletedEvent(payment, payment.getCreatedAt());
            case CANCELLED -> new PaymentCancelledEvent(payment, payment.getCreatedAt());
            case FAILED -> new PaymentFailedEvent(payment, payment.getCreatedAt(), List.of("Payment failed"));
            case PENDING -> throw new PaymentDomainException("Payment is still pending");
        };
    }

    private void publish(PaymentEvent event) {
        switch (event) {
            case PaymentCompletedEvent completed -> paymentCompletedMessagePublisher.publish(completed);
            case PaymentCancelledEvent cancelled -> paymentCancelledMessagePublisher.publish(cancelled);
            case PaymentFailedEvent failed -> paymentFailedMessagePublisher.publish(failed);
            default -> throw new IllegalStateException("Unexpected payment event: " + event);
        }
    }
}
