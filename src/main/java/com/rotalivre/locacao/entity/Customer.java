package com.rotalivre.locacao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String licenseNumber;

    @Column(nullable = false)
    private LocalDate licenseExpiresOn;

    protected Customer() {
    }

    public Customer(String name, String licenseNumber, LocalDate licenseExpiresOn) {
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.licenseExpiresOn = licenseExpiresOn;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public LocalDate getLicenseExpiresOn() {
        return licenseExpiresOn;
    }
}
