package com.example.demo.customer;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/customers/search")
    public List<Customer> getAll() {
        return (List<Customer>) this.customerRepository.findAll();
    }

    @PostMapping("/customers")
    public Customer create(@RequestBody Customer newCustomer) {
        this.customerRepository.save(newCustomer);
        return  newCustomer;
    }
}
