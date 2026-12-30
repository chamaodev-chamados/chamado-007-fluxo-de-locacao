package com.rotalivre.locacao.dto;

import com.rotalivre.locacao.entity.Customer;

import java.time.LocalDate;

public record CustomerResponse(Long id, String name, String licenseNumber, LocalDate licenseExpiresOn) {

    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getName(), customer.getLicenseNumber(),
                customer.getLicenseExpiresOn());
    }
}
