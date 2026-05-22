package com.nexcart.common.event.inventory;

import com.nexcart.common.event.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class InventoryReservedEvent extends BaseEvent {

    private String orderId;
    private List<String> reservationIds;

    public static InventoryReservedEvent create(String orderId,
                                                List<String> reservationIds,
                                                String correlationId) {
        InventoryReservedEvent event = InventoryReservedEvent.builder()
                .orderId(orderId)
                .reservationIds(reservationIds)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("INVENTORY_RESERVED");
        return event;
    }
}
