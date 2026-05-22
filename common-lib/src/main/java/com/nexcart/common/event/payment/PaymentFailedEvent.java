package com.nexcart.common.event.payment;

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
public class PaymentFailedEvent extends BaseEvent {

    private String orderId;
    private String reason;

    public static PaymentFailedEvent create(String orderId, String reason,
                                            String correlationId) {
        PaymentFailedEvent event = PaymentFailedEvent.builder()
                .orderId(orderId)
                .reason(reason)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("PAYMENT_FAILED");
        return event;
    }
}
