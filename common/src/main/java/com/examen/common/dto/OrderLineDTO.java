package com.examen.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderLineDTO implements Serializable {
    private String productId;
    private String productName;
    private int quantity;
    private double unitPrice;
    private double discount;
}