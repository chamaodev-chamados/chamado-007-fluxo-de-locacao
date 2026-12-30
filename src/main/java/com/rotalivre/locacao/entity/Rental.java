package com.rotalivre.locacao.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RentalStatus status;

    @Column(nullable = false)
    private LocalDateTime pickupAt;

    @Column(nullable = false)
    private LocalDateTime returnDueAt;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal dailyRate;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal rentalAmount;

    protected Rental() {
    }

    public Rental(Vehicle vehicle, Customer customer, LocalDateTime pickupAt, LocalDateTime returnDueAt,
                  BigDecimal rentalAmount) {
        this.vehicle = vehicle;
        this.customer = customer;
        this.pickupAt = pickupAt;
        this.returnDueAt = returnDueAt;
        this.dailyRate = vehicle.getDailyRate();
        this.rentalAmount = rentalAmount;
        this.status = RentalStatus.RESERVED;
    }

    public Long getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Customer getCustomer() {
        return customer;
    }

    public RentalStatus getStatus() {
        return status;
    }

    public LocalDateTime getPickupAt() {
        return pickupAt;
    }

    public LocalDateTime getReturnDueAt() {
        return returnDueAt;
    }

    public BigDecimal getDailyRate() {
        return dailyRate;
    }

    public BigDecimal getRentalAmount() {
        return rentalAmount;
    }
}
