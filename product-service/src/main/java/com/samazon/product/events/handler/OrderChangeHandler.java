package com.samazon.product.events.handler;

import com.samazon.product.events.model.OrderChangeModel;
import com.samazon.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

// handler for receiving JMS messages
@Slf4j
@Component
@RequiredArgsConstructor
public class OrderChangeHandler {
    private final ProductRepository repository;

    @JmsListener(destination = "orderChangeQueue")
    public void handle(OrderChangeModel change) {
        repository.decreaseStock(change.getProductId(), change.getQuantity());
        log.info("Received order, stock updated");
    }
}