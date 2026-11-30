package com.examen.orderservice.aggregate;

import com.examen.common.order.*;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDateTime;
import java.util.List;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class OrderAggregate {

    @AggregateIdentifier
    private String id;
    private String customerId;
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private String deliveryAddress;
    private String status;
    private List<OrderLineDTO> orderLines;

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        apply(new OrderCreatedEvent(
            command.getId(),
            command.getCustomerId(),
            command.getOrderDate(),
            command.getDeliveryDate(),
            command.getDeliveryAddress(),
            command.getStatus() != null ? command.getStatus() : "CREATED",
            command.getOrderLines()
        ));
    }

    @CommandHandler
    public void handle(UpdateOrderCommand command) {
        apply(new OrderUpdatedEvent(
            command.getId(),
            command.getCustomerId(),
            command.getOrderDate(),
            command.getDeliveryDate(),
            command.getDeliveryAddress(),
            command.getStatus(),
            command.getOrderLines()
        ));
    }

    @CommandHandler
    public void handle(DeleteOrderCommand command) {
        apply(new OrderDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.id = event.getId();
        this.customerId = event.getCustomerId();
        this.orderDate = event.getOrderDate();
        this.deliveryDate = event.getDeliveryDate();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
        this.orderLines = event.getOrderLines();
    }

    @EventSourcingHandler
    public void on(OrderUpdatedEvent event) {
        this.customerId = event.getCustomerId();
        this.orderDate = event.getOrderDate();
        this.deliveryDate = event.getDeliveryDate();
        this.deliveryAddress = event.getDeliveryAddress();
        this.status = event.getStatus();
        this.orderLines = event.getOrderLines();
    }

    @EventSourcingHandler
    public void on(OrderDeletedEvent event) {
        this.status = "DELETED";
    }
}