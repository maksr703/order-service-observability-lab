package io.github.maksr703.service;

import io.github.maksr703.client.ProductPriceProvider;
import io.github.maksr703.dto.CreateOrderRequest;
import io.github.maksr703.dto.OrderResponse;
import io.github.maksr703.entity.OrderEntity;
import io.github.maksr703.entity.OrderItemEntity;
import io.github.maksr703.entity.OrderStatus;
import io.github.maksr703.exception.OrderNotFoundException;
import io.github.maksr703.mapper.OrderMapper;
import io.github.maksr703.repository.OrderRepository;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final ProductPriceProvider productPriceProvider;
    private final OrderMapper orderMapper;

    @Override
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request, UUID customerId) {
        OrderEntity order = new OrderEntity();

        order.setCustomerId(customerId);
        order.setStatus(OrderStatus.NEW);
        order.setCurrency(request.currency());
        order.setCreatedAt(Instant.now());
        order.setUpdateAt(Instant.now());

        BigDecimal totalAmount = BigDecimal.ZERO;

        for(var item : request.items()) {

            BigDecimal unitPrice = productPriceProvider.getPrice(
                item.productId(),
                request.currency()
            );

            OrderItemEntity itemEntity = OrderItemEntity.builder()
                .productId(item.productId())
                .quantity(item.quantity())
                .unitPrice(unitPrice)
                .build();

            order.addItem(itemEntity);

            BigDecimal subtotal = unitPrice.multiply(
                BigDecimal.valueOf(item.quantity())
            );

            totalAmount = totalAmount.add(subtotal);
        }

        order.setTotalAmount(totalAmount);

        OrderEntity savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrder(UUID id) {

        OrderEntity order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));

        return orderMapper.toResponse(order) ;
    }


}
