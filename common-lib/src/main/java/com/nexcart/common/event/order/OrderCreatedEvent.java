package com.nexcart.common.event.order;

import com.nexcart.common.dto.OrderItemDto;
import com.nexcart.common.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class OrderCreatedEvent extends BaseEvent {

    private String orderId;
    private String userId;
    private List<OrderItemDto> items;
    private BigDecimal totalAmount;
    private String shippingAddress;

    public static OrderCreatedEvent create(String orderId, String userId,
                                           List<OrderItemDto> items,
                                           BigDecimal totalAmount,
                                           String shippingAddress,
                                           String correlationId) {
        OrderCreatedEvent event = OrderCreatedEvent.builder()
                .orderId(orderId)
                .userId(userId)
                .items(items)
                .totalAmount(totalAmount)
                .shippingAddress(shippingAddress)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("ORDER_CREATED");
        return event;
    }
}
