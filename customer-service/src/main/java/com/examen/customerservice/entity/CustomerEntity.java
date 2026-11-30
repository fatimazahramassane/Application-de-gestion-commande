package com.examen.customerservice.entity;

import com.examen.common.dto.CustomerDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerEntity {
    @Id
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
    private boolean active;

    public CustomerDTO toDTO() {
        return new CustomerDTO(id, name, address, email, phone);
    }
}
