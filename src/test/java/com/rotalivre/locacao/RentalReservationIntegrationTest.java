package com.rotalivre.locacao;

import com.rotalivre.locacao.entity.Vehicle;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class RentalReservationIntegrationTest extends IntegrationTest {

    private static final LocalDateTime PICKUP = NOW.plusDays(5);

    @Test
    void reserve_shouldCreateRentalWithContractedAmount() throws Exception {
        postReservation(newVehicle("99.99").getId(), newCustomer().getId(), PICKUP, PICKUP.plusDays(3))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("RESERVED"))
                .andExpect(jsonPath("$.dailyRate").value(99.99))
                .andExpect(jsonPath("$.rentalAmount").value(299.97));
    }

    @Test
    void reserve_shouldRejectOverlappingPeriod() throws Exception {
        Vehicle vehicle = newVehicle("100.00");
        postReservation(vehicle.getId(), newCustomer().getId(), PICKUP, PICKUP.plusDays(3))
                .andExpect(status().isCreated());

        postReservation(vehicle.getId(), newCustomer().getId(), PICKUP.plusDays(2), PICKUP.plusDays(4))
                .andExpect(status().isConflict());
    }

    @Test
    void reserve_shouldAcceptPeriodThatStartsWhenAnotherEnds() throws Exception {
        Vehicle vehicle = newVehicle("100.00");
        postReservation(vehicle.getId(), newCustomer().getId(), PICKUP, PICKUP.plusDays(3))
                .andExpect(status().isCreated());

        postReservation(vehicle.getId(), newCustomer().getId(), PICKUP.plusDays(3), PICKUP.plusDays(4))
                .andExpect(status().isCreated());
    }

    @Test
    void reserve_shouldRejectPickupThatIsNotInTheFuture() throws Exception {
        postReservation(newVehicle("100.00").getId(), newCustomer().getId(), NOW, NOW.plusDays(1))
                .andExpect(status().isConflict());
    }

    @Test
    void reserve_shouldReturnNotFoundForUnknownVehicle() throws Exception {
        postReservation(999_999L, newCustomer().getId(), PICKUP, PICKUP.plusDays(1))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Veículo não encontrado."));
    }

    @Test
    void findById_shouldReturnNotFoundForUnknownRental() throws Exception {
        mockMvc.perform(get("/rentals/{id}", 999_999L))
                .andExpect(status().isNotFound());
    }
}
