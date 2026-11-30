package com.examen.orderservice.query;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders_read_model")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderReadModel {

    @Id
    private String id;
    private String customerId;
    private LocalDateTime orderDate;
    private LocalDateTime deliveryDate;
    private String deliveryAddress;
    private String status;
    private Double totalAmount;
}