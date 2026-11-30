package com.examen.inventoryservice.aggregate;

import com.examen.common.inventory.*;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
@NoArgsConstructor
public class ProductAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private Double price;
    private Integer stockQuantity;
    private String state;
    private String categoryId;
    private boolean active;

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        apply(new ProductCreatedEvent(
            command.getId(), command.getName(), command.getPrice(),
            command.getStockQuantity(), command.getState(), command.getCategoryId()
        ));
    }

    @CommandHandler
    public void handle(UpdateProductCommand command) {
        apply(new ProductUpdatedEvent(
            command.getId(), command.getName(), command.getPrice(),
            command.getStockQuantity(), command.getState(), command.getCategoryId()
        ));
    }

    @CommandHandler
    public void handle(DeleteProductCommand command) {
        apply(new ProductDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.stockQuantity = event.getStockQuantity();
        this.state = event.getState();
        this.categoryId = event.getCategoryId();
        this.active = true;
    }

    @EventSourcingHandler
    public void on(ProductUpdatedEvent event) {
        this.name = event.getName();
        this.price = event.getPrice();
        this.stockQuantity = event.getStockQuantity();
        this.state = event.getState();
        this.categoryId = event.getCategoryId();
    }

    @EventSourcingHandler
    public void on(ProductDeletedEvent event) {
        this.active = false;
    }
}
