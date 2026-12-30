package com.rotalivre.locacao.dto;

import com.rotalivre.locacao.entity.Rental;
import com.rotalivre.locacao.entity.RentalStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RentalResponse(
        Long id,
        Long vehicleId,
        Long customerId,
        RentalStatus status,
        LocalDateTime pickupAt,
        LocalDateTime returnDueAt,
        BigDecimal dailyRate,
        BigDecimal rentalAmount) {

    public static RentalResponse from(Rental rental) {
        return new RentalResponse(
                rental.getId(),
                rental.getVehicle().getId(),
                rental.getCustomer().getId(),
                rental.getStatus(),
                rental.getPickupAt(),
                rental.getReturnDueAt(),
                rental.getDailyRate(),
                rental.getRentalAmount());
    }
}
