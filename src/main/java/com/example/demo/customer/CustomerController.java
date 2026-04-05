package com.example.demo.customer;


import brave.Response;
import com.example.demo.DemoApplication;
import com.example.demo.dtos.CustomerDTO;
import com.example.demo.services.CustomerService;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import org.apache.juli.logging.Log;
import org.apache.juli.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CustomerController {

    private static final Log logger = LogFactory.getLog(DemoApplication.class);

    @Autowired
    private CustomerService customerService;

    @WithSpan
    @GetMapping("/customers/search")
    public ResponseEntity<Iterable<Customer>> getAll() {
        return ResponseEntity.ok().body(this.customerService.findAll());
    }

    @WithSpan
    @PostMapping("/customers")
    public ResponseEntity<Customer> create(@RequestBody CustomerDTO newCustomer) {
        return ResponseEntity.ok().body(this.customerService.createCustomer(newCustomer));
    }
}
