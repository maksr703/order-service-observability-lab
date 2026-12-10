package io.github.maksr703.mapper;

import io.github.maksr703.dto.OrderItemResponse;
import io.github.maksr703.dto.OrderResponse;
import io.github.maksr703.entity.OrderEntity;
import io.github.maksr703.entity.OrderItemEntity;
import java.math.BigDecimal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    unmappedTargetPolicy = ReportingPolicy.ERROR,
    imports = BigDecimal.class
)
public interface OrderMapper {

    OrderResponse toResponse(OrderEntity orderEntity);

    @Mapping(
        target = "subtotal",
        expression = "java(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))"
    )
    OrderItemResponse toResponse(OrderItemEntity item);

}
