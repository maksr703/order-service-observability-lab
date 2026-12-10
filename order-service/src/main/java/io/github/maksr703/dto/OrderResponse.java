package io.github.maksr703.dto;

import io.github.maksr703.entity.OrderStatus;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record OrderResponse(
    UUID id,

    UUID customerId,

    OrderStatus status,

    List<OrderItemResponse> items,

    BigDecimal totalAmount,

    String currency,

    Instant createdAt
) {

}
