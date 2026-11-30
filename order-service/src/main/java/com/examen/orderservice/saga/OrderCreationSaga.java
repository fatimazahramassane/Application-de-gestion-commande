package com.examen.orderservice.saga;

import com.examen.common.order.OrderCreatedEvent;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@ProcessingGroup("saga")
public class OrderCreationSaga {

    private static final Logger log = LoggerFactory.getLogger(OrderCreationSaga.class);
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrderCreationSaga(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {
        log.info("SAGA triggered for order: {}", event.getId());
        // Étape 1 : demander à InventoryService de vérifier/décrémenter le stock
        try {
            kafkaTemplate.send("inventory-decrement-stock", event.getId(), event);
            log.info("Stock decrement request sent to inventory-service");
        } catch (Exception e) {
            log.error("Failed to send stock decrement request", e);
        }
    }
}