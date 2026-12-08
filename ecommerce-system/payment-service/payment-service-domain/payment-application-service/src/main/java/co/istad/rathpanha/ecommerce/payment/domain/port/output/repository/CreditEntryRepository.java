package co.istad.rathpanha.ecommerce.payment.domain.port.output.repository;

import co.istad.rathpanha.ecommerce.payment.domain.entity.CreditEntry;
import com.mptc.training.ecommerce.domain.valueobject.CustomerId;

import java.util.Optional;

public interface CreditEntryRepository {

  CreditEntry save(CreditEntry creditEntry);

  Optional<CreditEntry> findByCustomerId(CustomerId customerId);
}