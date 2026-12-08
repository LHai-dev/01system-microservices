package com.mptc.training.ecommerce.order.domain.mapper;

import com.mptc.training.ecommerce.domain.valueobject.StreetAddress;
import com.mptc.training.ecommerce.order.domain.dto.CommandOrderAddress;
import com.mptc.training.ecommerce.order.domain.dto.CommandOrderItem;
import com.mptc.training.ecommerce.order.domain.dto.CreateOrderCommand;
import com.mptc.training.ecommerce.order.domain.entity.Order;
import com.mptc.training.ecommerce.order.domain.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderDomainMapper {

    @Mapping(source = "customerId", target = "customerId.value")
    @Mapping(source = "businessId", target = "businessId.value")
    @Mapping(source = "price", target = "price.amount")
    Order createOrderCommandToOrder(CreateOrderCommand createOrderCommand);

    @Mapping(source = "postCode", target = "postalCode")
    @Mapping(target = "id", ignore = true)
    StreetAddress commandOrderAddressToStreetAddress(CommandOrderAddress address);

    @Mapping(source = "productId", target = "product.id.value")
    @Mapping(source = "price", target = "price.amount")
    @Mapping(source = "subTotal", target = "subTotal.amount")
    OrderItem commandOrderItemToOrderItem(CommandOrderItem commandOrderItem);

}