package com.examen.customerservice.query;

import com.examen.common.customer.*;
import com.examen.customerservice.entity.CustomerEntity;
import com.examen.customerservice.repository.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CustomerEventHandler {

    private final CustomerRepository customerRepository;

    public CustomerEventHandler(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @EventHandler
    @Transactional
    public void on(CustomerCreatedEvent event) {
        CustomerEntity entity = new CustomerEntity();
        entity.setId(event.getId());
        entity.setName(event.getName());
        entity.setAddress(event.getAddress());
        entity.setEmail(event.getEmail());
        entity.setPhone(event.getPhone());
        entity.setActive(true);
        customerRepository.save(entity);
    }

    @EventHandler
    @Transactional
    public void on(CustomerUpdatedEvent event) {
        customerRepository.findById(event.getId()).ifPresent(entity -> {
            entity.setName(event.getName());
            entity.setAddress(event.getAddress());
            entity.setEmail(event.getEmail());
            entity.setPhone(event.getPhone());
            customerRepository.save(entity);
        });
    }

    @EventHandler
    @Transactional
    public void on(CustomerDeletedEvent event) {
        customerRepository.deleteById(event.getId());
    }
}
