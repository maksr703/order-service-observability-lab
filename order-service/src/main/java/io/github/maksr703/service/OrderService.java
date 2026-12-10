package io.github.maksr703.service;

import io.github.maksr703.dto.CreateOrderRequest;
import io.github.maksr703.dto.OrderResponse;
import java.util.UUID;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request, UUID customerId);

    OrderResponse getOrder(UUID id);
}
