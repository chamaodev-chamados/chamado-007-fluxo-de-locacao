package com.rotalivre.locacao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String plate;

    @Column(nullable = false)
    private String model;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private VehicleCategory category;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyRate;

    protected Vehicle() {
    }

    public Vehicle(String plate, String model, VehicleCategory category, BigDecimal dailyRate) {
        this.plate = plate;
        this.model = model;
        this.category = category;
        this.dailyRate = dailyRate;
    }

    public Long getId() {
        return id;
    }

    public String getPlate() {
        return plate;
    }

    public String getModel() {
        return model;
    }

    public VehicleCategory getCategory() {
        return category;
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }
}
