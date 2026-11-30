package com.examen.orderservice.query;

import com.examen.common.order.OrderCreatedEvent;
import com.examen.common.order.OrderDeletedEvent;
import com.examen.common.order.OrderUpdatedEvent;
import com.examen.common.order.OrderLineDTO;
import org.axonframework.config.ProcessingGroup;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ProcessingGroup("query-side")
public class OrderEventHandler {

    private final OrderRepository repository;

    public OrderEventHandler(OrderRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(OrderCreatedEvent event) {
        double total = calculateTotal(event.getOrderLines());
        OrderReadModel model = OrderReadModel.builder()
                .id(event.getId())
                .customerId(event.getCustomerId())
                .orderDate(event.getOrderDate())
                .deliveryDate(event.getDeliveryDate())
                .deliveryAddress(event.getDeliveryAddress())
                .status(event.getStatus())
                .totalAmount(total)
                .build();
        repository.save(model);
    }

    @EventHandler
    public void on(OrderUpdatedEvent event) {
        repository.findById(event.getId()).ifPresent(model -> {
            model.setCustomerId(event.getCustomerId());
            model.setOrderDate(event.getOrderDate());
            model.setDeliveryDate(event.getDeliveryDate());
            model.setDeliveryAddress(event.getDeliveryAddress());
            model.setStatus(event.getStatus());
            model.setTotalAmount(calculateTotal(event.getOrderLines()));
            repository.save(model);
        });
    }

    @EventHandler
    public void on(OrderDeletedEvent event) {
        repository.deleteById(event.getId());
    }

    private double calculateTotal(List<OrderLineDTO> lines) {
        if (lines == null) return 0.0;
        return lines.stream().mapToDouble(line -> {
            double price = line.getUnitPrice() != null ? line.getUnitPrice().doubleValue() : 0.0;
            int qty = line.getQuantity() != null ? line.getQuantity() : 0;
            double disc = line.getDiscount() != null ? line.getDiscount().doubleValue() : 0.0;
            return (price * qty) - disc;
        }).sum();
    }
}