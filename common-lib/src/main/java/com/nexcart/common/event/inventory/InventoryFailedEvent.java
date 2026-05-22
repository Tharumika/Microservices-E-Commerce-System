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
public class InventoryFailedEvent extends BaseEvent {

    private String orderId;
    private String reason;
    private List<String> failedItems;

    public static InventoryFailedEvent create(String orderId, String reason,
                                              List<String> failedItems,
                                              String correlationId) {
        InventoryFailedEvent event = InventoryFailedEvent.builder()
                .orderId(orderId)
                .reason(reason)
                .failedItems(failedItems)
                .correlationId(correlationId)
                .build();
        event.initializeEvent("INVENTORY_FAILED");
        return event;
    }
}
