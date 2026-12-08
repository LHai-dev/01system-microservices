package co.istad.rathpanha.ecommerce.payment.persistence.credithistory.mapper;

import co.istad.rathpanha.ecommerce.payment.domain.entity.CreditHistory;
import co.istad.rathpanha.ecommerce.payment.persistence.credithistory.entity.CreditHistoryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
@Mapper(componentModel = "spring")
public interface CreditHistoryPersistenceMapper {

  @Mapping(source = "id.value", target = "id")
  @Mapping(source = "customerId.value", target = "customerId")
  @Mapping(source = "amount.amount", target = "amount")
  @Mapping(target = "type", source = "transactionType")
  CreditHistoryEntity creditHistoryToCreditHistoryEntity(CreditHistory creditHistory);

  @Mapping(target = "creditHistoryId.value", source = "id")
  @Mapping(target = "customerId.value", source = "customerId")
  @Mapping(target = "amount.amount", source = "amount")
  @Mapping(target = "transactionType", source = "type")
  CreditHistory creditHistoryEntityToCreditHistory(CreditHistoryEntity creditHistoryEntity);

}