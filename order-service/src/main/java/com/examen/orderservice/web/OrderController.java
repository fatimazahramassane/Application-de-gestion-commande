package com.examen.orderservice.web;

import com.examen.common.order.CreateOrderCommand;
import com.examen.orderservice.query.OrderReadModel;
import com.examen.orderservice.query.OrderRepository;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final CommandGateway commandGateway;
    private final OrderRepository repository;

    public OrderController(CommandGateway commandGateway, OrderRepository repository) {
        this.commandGateway = commandGateway;
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody CreateOrderCommand command) {
        command.setId(UUID.randomUUID().toString());
        if (command.getOrderDate() == null) command.setOrderDate(LocalDateTime.now());
        if (command.getStatus() == null) command.setStatus("CREATED");
        commandGateway.sendAndWait(command);
        return ResponseEntity.ok(command.getId());
    }

    @GetMapping
    public List<OrderReadModel> getAllOrders() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderReadModel> getOrderById(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}