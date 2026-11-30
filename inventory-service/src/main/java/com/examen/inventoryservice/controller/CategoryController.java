package com.examen.inventoryservice.controller;

import com.examen.common.dto.CategoryDTO;
import com.examen.common.inventory.*;
import com.examen.inventoryservice.query.CategoryQueryService;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CommandGateway commandGateway;
    private final CategoryQueryService queryService;

    public CategoryController(CommandGateway commandGateway, CategoryQueryService queryService) {
        this.commandGateway = commandGateway;
        this.queryService = queryService;
    }

    @PostMapping
    public CompletableFuture<String> createCategory(@RequestBody CreateCategoryCommand command) {
        command.setId(UUID.randomUUID().toString());
        return commandGateway.send(command);
    }

    @PutMapping("/{id}")
    public CompletableFuture<String> updateCategory(@PathVariable String id, @RequestBody UpdateCategoryCommand command) {
        command.setId(id);
        return commandGateway.send(command);
    }

    @DeleteMapping("/{id}")
    public CompletableFuture<String> deleteCategory(@PathVariable String id) {
        return commandGateway.send(new DeleteCategoryCommand(id));
    }

    @GetMapping
    public ResponseEntity<List<CategoryDTO>> getAllCategories() {
        return ResponseEntity.ok(queryService.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable String id) {
        return ResponseEntity.ok(queryService.getCategoryById(id));
    }
}
