package com.miniproject.librarysystem.controller;

import com.miniproject.librarysystem.dto.CustomerDto;
import com.miniproject.librarysystem.service.CustomerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    private static final Logger log = LoggerFactory.getLogger(CustomerController.class);

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @GetMapping("/{customerId}")
    @Transactional(readOnly = true)
    public ResponseEntity<CustomerDto> getCustomer(
            @PathVariable Long customerId) {

        log.info("Incoming request: GET /api/customers/{}", customerId);

        CustomerDto response = customerService.getCustomer(customerId);

        log.info("Outgoing response: {}", response);
        return ResponseEntity.ok(response);
    }
}
