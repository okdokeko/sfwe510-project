package com.samazon.order.events.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Model for the JMS (shared w product service)
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class OrderChangeModel {
    private String action;
    private Long orderId;
    private Long productId;
    private Integer quantity;
}