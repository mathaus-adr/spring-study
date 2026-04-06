package com.example.demo.services;

import com.example.demo.customer.Customer;
import com.example.demo.repositories.CustomerRepository;
import com.example.demo.dtos.CustomerDTO;
import com.example.demo.integrations.CreditCardCoreIntegration;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private CreditCardCoreIntegration creditCardCoreIntegration;

    @WithSpan
    @Transactional
    public Customer createCustomer(CustomerDTO customerDTO) {
        Customer customerEntity = new Customer();
        customerEntity.setName(customerDTO.name());
        customerEntity.setEmail(customerDTO.email());
        customerEntity.setDocumentNumber(customerDTO.documentNumber());
        Customer savedCustomer = this.customerRepository.save(customerEntity);
        this.creditCardCoreIntegration.createCustomer(savedCustomer);
        return savedCustomer;
    }

    @WithSpan
    public Iterable<Customer> findAll() {
        return this.customerRepository.findAll();
    }
}
