package com.examen.inventoryservice.entity;

import com.examen.common.dto.ProductDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductEntity {
    @Id
    private String id;
    private String name;
    private Double price;
    private Integer stockQuantity;
    private String state;
    private String categoryId;
    private boolean active;

    public ProductDTO toDTO() {
        return new ProductDTO(id, name, price, stockQuantity, state, categoryId);
    }
}
