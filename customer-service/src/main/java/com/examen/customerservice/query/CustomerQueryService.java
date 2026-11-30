package com.examen.customerservice.query;

import com.examen.common.dto.CustomerDTO;
import com.examen.customerservice.entity.CustomerEntity;
import com.examen.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class CustomerQueryService {

    private final CustomerRepository customerRepository;

    public CustomerQueryService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll().stream()
            .map(CustomerEntity::toDTO)
            .collect(Collectors.toList());
    }

    public CustomerDTO getCustomerById(String id) {
        CustomerEntity entity = customerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
        return entity.toDTO();
    }
}
