package com.rotalivre.locacao.dto;

import com.rotalivre.locacao.entity.Vehicle;
import com.rotalivre.locacao.entity.VehicleCategory;

import java.math.BigDecimal;

public record VehicleResponse(Long id, String plate, String model, VehicleCategory category, BigDecimal dailyRate) {

    public static VehicleResponse from(Vehicle vehicle) {
        return new VehicleResponse(vehicle.getId(), vehicle.getPlate(), vehicle.getModel(), vehicle.getCategory(),
                vehicle.getDailyRate());
    }
}
