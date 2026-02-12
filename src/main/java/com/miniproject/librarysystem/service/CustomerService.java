package com.miniproject.librarysystem.service;

import com.miniproject.librarysystem.dto.CustomerDto;
import com.miniproject.librarysystem.external.customer.CustomerClient;
import com.miniproject.librarysystem.external.customer.dto.CustomerResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CustomerService {

    private static final Logger log =
            LoggerFactory.getLogger(CustomerService.class);

    private final CustomerClient customerClient;

    public CustomerService(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    public CustomerDto getCustomer(Long customerId) {

        try {
            CustomerResponseDto external = customerClient.getCustomer(customerId);

            return new CustomerDto(
                    external.getId(),
                    external.getName(),
                    external.getUsername(),
                    external.getEmail(),
                    external.getAddress() != null
                            ? external.getAddress().getCity()
                            : null,
                    external.getCompany() != null
                            ? external.getCompany().getName()
                            : null
            );

        } catch (Exception ex) {
            log.error("Failed to fetch customer {} from external service",
                    customerId, ex);

            // let GlobalExceptionHandler decide HTTP response
            throw ex;
        }
    }
}
