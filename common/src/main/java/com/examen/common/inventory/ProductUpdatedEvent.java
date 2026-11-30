package com.examen.common.inventory;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductUpdatedEvent {
    private String id;
    private String name;
    private Double price;
    private Integer stockQuantity;
    private String state;
    private String categoryId;
}
