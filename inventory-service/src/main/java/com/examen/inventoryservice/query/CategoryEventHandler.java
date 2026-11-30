package com.examen.inventoryservice.query;

import com.examen.common.inventory.*;
import com.examen.inventoryservice.entity.CategoryEntity;
import com.examen.inventoryservice.repository.CategoryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class CategoryEventHandler {

    private final CategoryRepository categoryRepository;

    public CategoryEventHandler(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @EventHandler
    @Transactional
    public void on(CategoryCreatedEvent event) {
        CategoryEntity entity = new CategoryEntity();
        entity.setId(event.getId());
        entity.setName(event.getName());
        entity.setDescription(event.getDescription());
        entity.setActive(true);
        categoryRepository.save(entity);
    }

    @EventHandler
    @Transactional
    public void on(CategoryUpdatedEvent event) {
        categoryRepository.findById(event.getId()).ifPresent(entity -> {
            entity.setName(event.getName());
            entity.setDescription(event.getDescription());
            categoryRepository.save(entity);
        });
    }

    @EventHandler
    @Transactional
    public void on(CategoryDeletedEvent event) {
        categoryRepository.deleteById(event.getId());
    }
}
