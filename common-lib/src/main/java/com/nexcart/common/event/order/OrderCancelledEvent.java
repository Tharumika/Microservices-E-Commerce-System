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
public class OrderCancelledEvent extends BaseEvent {

    private String orderId;
    private String userId;
    private String reason;

    public static OrderCancelledEvent create(String orderId, String userId,
                                             String reason, String correlationId) {
        OrderCancelledEvent event = OrderCancelledEvent.builder()
                .orderId(orderId)
                .userId(userId)
                .reason(reason)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("ORDER_CANCELLED");
        return event;
    }
}
