package com.examen.inventoryservice.query;

import com.examen.common.dto.CategoryDTO;
import com.examen.inventoryservice.entity.CategoryEntity;
import com.examen.inventoryservice.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class CategoryQueryService {

    private final CategoryRepository categoryRepository;

    public CategoryQueryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
            .map(CategoryEntity::toDTO)
            .collect(Collectors.toList());
    }

    public CategoryDTO getCategoryById(String id) {
        CategoryEntity entity = categoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        return entity.toDTO();
    }
}
