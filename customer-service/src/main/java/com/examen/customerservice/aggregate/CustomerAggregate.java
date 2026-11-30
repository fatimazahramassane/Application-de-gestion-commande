package com.examen.customerservice.aggregate;

import com.examen.common.customer.*;
import lombok.NoArgsConstructor;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateMember;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.axonframework.eventsourcing.EventSourcingHandler;

import java.util.ArrayList;
import java.util.List;

@Aggregate
@NoArgsConstructor
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
    private boolean active;

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        apply(new CustomerCreatedEvent(
            command.getId(),
            command.getName(),
            command.getAddress(),
            command.getEmail(),
            command.getPhone()
        ));
    }

    @CommandHandler
    public void handle(UpdateCustomerCommand command) {
        apply(new CustomerUpdatedEvent(
            command.getId(),
            command.getName(),
            command.getAddress(),
            command.getEmail(),
            command.getPhone()
        ));
    }

    @CommandHandler
    public void handle(DeleteCustomerCommand command) {
        apply(new CustomerDeletedEvent(command.getId()));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
        this.active = true;
    }

    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event) {
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }

    @EventSourcingHandler
    public void on(CustomerDeletedEvent event) {
        this.active = false;
    }
}
