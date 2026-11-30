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
public class CategoryAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private String description;
    private boolean active;

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {
        apply(new CategoryCreatedEvent(command.getId(), command.getName(), command.getDescription()));
    }

    @CommandHandler
    public void handle(UpdateCategoryCommand command) {
        apply(new CategoryUpdatedEvent(command.getId(), command.getName(), command.getDescription()));
    }

    @CommandHandler
    public void handle(DeleteCategoryCommand command) {
        apply(new CategoryDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.description = event.getDescription();
        this.active = true;
    }

    @EventSourcingHandler
    public void on(CategoryUpdatedEvent event) {
        this.name = event.getName();
        this.description = event.getDescription();
    }

    @EventSourcingHandler
    public void on(CategoryDeletedEvent event) {
        this.active = false;
    }
}
