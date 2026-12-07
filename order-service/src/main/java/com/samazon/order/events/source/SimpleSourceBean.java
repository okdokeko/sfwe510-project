package com.samazon.order.events.source;

import com.samazon.order.events.model.OrderChangeModel;
import com.samazon.order.model.Order;
import com.samazon.order.model.OrderItem;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

// Bean as listener for the JMS
@Component
public class SimpleSourceBean {
    private final JmsTemplate jmsTemplate;

    public SimpleSourceBean(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void publishOrderChange(String action, Order order) {
        for (OrderItem item : order.getItems()) {
            jmsTemplate.convertAndSend("orderChangeQueue",
                    new OrderChangeModel(action, order.getOrderId(), item.getProductId(), item.getQuantity()));
        }
    }
}