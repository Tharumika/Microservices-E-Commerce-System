package com.nexcart.common.event.payment;

import com.nexcart.common.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class PaymentRefundedEvent extends BaseEvent {

    private String orderId;
    private String paymentId;
    private BigDecimal refundAmount;

    public static PaymentRefundedEvent create(String orderId, String paymentId,
                                              BigDecimal refundAmount,
                                              String correlationId) {
        PaymentRefundedEvent event = PaymentRefundedEvent.builder()
                .orderId(orderId)
                .paymentId(paymentId)
                .refundAmount(refundAmount)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("PAYMENT_REFUNDED");
        return event;
    }
}
