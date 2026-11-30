package com.examen.customerservice.controller;

import com.examen.common.customer.*;
import com.examen.common.dto.CustomerDTO;
import com.examen.customerservice.query.CustomerQueryService;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CommandGateway commandGateway;
    private final CustomerQueryService queryService;

    public CustomerController(CommandGateway commandGateway, CustomerQueryService queryService) {
        this.commandGateway = commandGateway;
        this.queryService = queryService;
    }

    @PostMapping
    public CompletableFuture<String> createCustomer(@RequestBody CreateCustomerCommand command) {
        command.setId(UUID.randomUUID().toString());
        return commandGateway.send(command);
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> updateCustomer(@PathVariable String id, @RequestBody UpdateCustomerCommand command) {
        command.setId(id);
        return commandGateway.send(command);
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<String> deleteCustomer(@PathVariable String id) {
        return commandGateway.send(new DeleteCustomerCommand(id));
    }

    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {
        return ResponseEntity.ok(queryService.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(@PathVariable String id) {
        return ResponseEntity.ok(queryService.getCustomerById(id));
    }
}
