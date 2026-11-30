package com.examen.inventoryservice.controller;

import com.examen.common.dto.ProductDTO;
import com.examen.common.inventory.*;
import com.examen.inventoryservice.query.ProductQueryService;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final CommandGateway commandGateway;
    private final ProductQueryService queryService;

    public ProductController(CommandGateway commandGateway, ProductQueryService queryService) {
        this.commandGateway = commandGateway;
        this.queryService = queryService;
    }

    @PostMapping
    public CompletableFuture<String> createProduct(@RequestBody CreateProductCommand command) {
        command.setId(UUID.randomUUID().toString());
        return commandGateway.send(command);
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> updateProduct(@PathVariable String id, @RequestBody UpdateProductCommand command) {
        command.setId(id);
        return commandGateway.send(command);
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<String> deleteProduct(@PathVariable String id) {
        return commandGateway.send(new DeleteProductCommand(id));
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        return ResponseEntity.ok(queryService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable String id) {
        return ResponseEntity.ok(queryService.getProductById(id));
    }
}
