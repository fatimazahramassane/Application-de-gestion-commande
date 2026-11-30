package com.examen.inventoryservice.query;

import com.examen.common.inventory.*;
import com.examen.inventoryservice.entity.ProductEntity;
import com.examen.inventoryservice.repository.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class ProductEventHandler {

    private final ProductRepository productRepository;

    public ProductEventHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @EventHandler
    @Transactional
    public void on(ProductCreatedEvent event) {
        ProductEntity entity = new ProductEntity();
        entity.setId(event.getId());
        entity.setName(event.getName());
        entity.setPrice(event.getPrice());
        entity.setStockQuantity(event.getStockQuantity());
        entity.setState(event.getState());
        entity.setCategoryId(event.getCategoryId());
        entity.setActive(true);
        productRepository.save(entity);
    }

    @EventHandler
    @Transactional
    public void on(ProductUpdatedEvent event) {
        productRepository.findById(event.getId()).ifPresent(entity -> {
            entity.setName(event.getName());
            entity.setPrice(event.getPrice());
            entity.setStockQuantity(event.getStockQuantity());
            entity.setState(event.getState());
            entity.setCategoryId(event.getCategoryId());
            productRepository.save(entity);
        });
    }

    @EventHandler
    @Transactional
    public void on(ProductDeletedEvent event) {
        productRepository.deleteById(event.getId());
    }
}
