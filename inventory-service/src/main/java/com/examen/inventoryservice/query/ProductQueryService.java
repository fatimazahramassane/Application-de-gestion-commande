package com.examen.inventoryservice.query;

import com.examen.common.dto.ProductDTO;
import com.examen.inventoryservice.entity.ProductEntity;
import com.examen.inventoryservice.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProductQueryService {

    private final ProductRepository productRepository;

    public ProductQueryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
            .map(ProductEntity::toDTO)
            .collect(Collectors.toList());
    }

    public ProductDTO getProductById(String id) {
        ProductEntity entity = productRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return entity.toDTO();
    }
}
