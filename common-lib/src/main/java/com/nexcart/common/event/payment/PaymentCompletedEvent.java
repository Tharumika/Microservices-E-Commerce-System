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
public class PaymentCompletedEvent extends BaseEvent {

    private String orderId;
    private String paymentId;
    private String transactionRef;

    public static PaymentCompletedEvent create(String orderId, String paymentId,
                                               String transactionRef,
                                               String correlationId) {
        PaymentCompletedEvent event = PaymentCompletedEvent.builder()
                .orderId(orderId)
                .paymentId(paymentId)
                .transactionRef(transactionRef)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("PAYMENT_COMPLETED");
        return event;
    }
}
