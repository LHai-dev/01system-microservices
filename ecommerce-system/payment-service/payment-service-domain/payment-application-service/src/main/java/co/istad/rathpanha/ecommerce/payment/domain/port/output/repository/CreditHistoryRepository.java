package co.istad.rathpanha.ecommerce.payment.domain.port.output.repository;

import co.istad.rathpanha.ecommerce.payment.domain.entity.CreditHistory;
import com.mptc.training.ecommerce.domain.valueobject.CustomerId;

import java.util.List;
import java.util.Optional;

public interface CreditHistoryRepository {

  CreditHistory save(CreditHistory creditHistory);

  Optional<List<CreditHistory>> findByCustomerId(CustomerId customerId);
}