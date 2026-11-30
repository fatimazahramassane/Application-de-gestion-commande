package com.examen.inventoryservice.entity;

import com.examen.common.dto.CategoryDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryEntity {
    @Id
    private String id;
    private String name;
    private String description;
    private boolean active;

    public CategoryDTO toDTO() {
        return new CategoryDTO(id, name, description);
    }
}
