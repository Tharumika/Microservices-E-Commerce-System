package com.nexcart.common.event.order;

import com.nexcart.common.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class OrderConfirmedEvent extends BaseEvent {

    private String orderId;
    private String userId;

    public static OrderConfirmedEvent create(String orderId, String userId, String correlationId) {
        OrderConfirmedEvent event = OrderConfirmedEvent.builder()
                .orderId(orderId)
                .userId(userId)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("ORDER_CONFIRMED");
        return event;
    }
}
