package com.miniproject.librarysystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

public class CustomerDto {

    private Long customerId;
    private String name;
    private String username;
    private String email;
    private String city;
    private String companyName;

    public CustomerDto(Long customerId, String name, String username, String email, String city, String companyName) {
        this.customerId = customerId;
        this.name = name;
        this.username = username;
        this.email = email;
        this.city = city;
        this.companyName = companyName;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
