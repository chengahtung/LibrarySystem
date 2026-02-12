package com.miniproject.librarysystem.external.customer;

import com.miniproject.librarysystem.external.customer.dto.CustomerResponseDto;
import com.miniproject.librarysystem.exception.ExternalApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class CustomerClient {

    private static final Logger log =
            LoggerFactory.getLogger(CustomerClient.class);

    private final WebClient customerWebClient;

    public CustomerClient(WebClient customerWebClient) {
        this.customerWebClient = customerWebClient;
    }

    public CustomerResponseDto getCustomer(Long customerId) {

        log.info("Calling external API: /users/{}", customerId);

        try {
            return customerWebClient.get()
                    .uri("/users/{id}", customerId)
                    .retrieve()
                    .bodyToMono(CustomerResponseDto.class)
                    .block();

        } catch (WebClientResponseException ex) {
            // HTTP 4xx / 5xx from external API
            log.warn("External API HTTP error: status={}, body={}",
                    ex.getStatusCode(),
                    ex.getResponseBodyAsString());

            // propagate exact HTTP error upward
            throw ex;

        } catch (Exception ex) {
            // network error, timeout, DNS, etc.
            log.error("External API infrastructure failure", ex);
            throw new ExternalApiException("External customer API unavailable");
        }
    }
}
