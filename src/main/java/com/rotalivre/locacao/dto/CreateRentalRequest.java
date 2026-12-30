package com.rotalivre.locacao.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record CreateRentalRequest(
        @NotNull Long vehicleId,
        @NotNull Long customerId,
        @NotNull LocalDateTime pickupAt,
        @NotNull LocalDateTime returnDueAt) {
}
