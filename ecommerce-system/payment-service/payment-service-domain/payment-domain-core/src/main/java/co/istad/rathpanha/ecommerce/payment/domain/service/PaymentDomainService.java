package co.istad.rathpanha.ecommerce.payment.domain.service;

import co.istad.rathpanha.ecommerce.payment.domain.event.PaymentEvent;
import com.mptc.training.ecommerce.domain.valueobject.PaymentStatus;
import co.istad.rathpanha.ecommerce.payment.domain.entity.CreditEntry;
import co.istad.rathpanha.ecommerce.payment.domain.entity.CreditHistory;
import co.istad.rathpanha.ecommerce.payment.domain.entity.Payment;

import java.util.List;

public interface PaymentDomainService {

  PaymentEvent validateAndInitiatePayment(Payment payment,
                                          CreditEntry creditEntry,
                                          List<CreditHistory> creditHistories,
                                          List<String> failureMessages);

  PaymentEvent validateAndCancelPayment(Payment payment,
                                        CreditEntry creditEntry,
                                        List<CreditHistory> creditHistories,
                                        List<String> failureMessages);
}