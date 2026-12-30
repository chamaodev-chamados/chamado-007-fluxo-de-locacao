package com.rotalivre.locacao;

import com.rotalivre.locacao.entity.Customer;
import com.rotalivre.locacao.entity.Vehicle;
import com.rotalivre.locacao.entity.VehicleCategory;
import com.rotalivre.locacao.repository.CustomerRepository;
import com.rotalivre.locacao.repository.RentalRepository;
import com.rotalivre.locacao.repository.VehicleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.concurrent.atomic.AtomicInteger;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
@Import(IntegrationTest.ClockTestConfig.class)
public abstract class IntegrationTest {

    /** Momento "atual" no início de cada teste, no horário da locadora. */
    protected static final LocalDateTime NOW = LocalDateTime.of(2027, 3, 10, 12, 0);

    private static final AtomicInteger PLATES = new AtomicInteger();

    @TestConfiguration
    static class ClockTestConfig {

        @Bean
        @Primary
        MutableClock testClock() {
            return new MutableClock(ZoneId.of("America/Sao_Paulo"));
        }
    }

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected MutableClock clock;

    @Autowired
    protected VehicleRepository vehicleRepository;

    @Autowired
    protected CustomerRepository customerRepository;

    @Autowired
    protected RentalRepository rentalRepository;

    @BeforeEach
    void resetClock() {
        clock.setTo(NOW);
    }

    protected Vehicle newVehicle(String dailyRate) {
        String plate = "TST%04d".formatted(PLATES.incrementAndGet());
        return vehicleRepository.save(
                new Vehicle(plate, "Carro de teste", VehicleCategory.HATCH, new BigDecimal(dailyRate)));
    }

    protected Customer newCustomer() {
        return newCustomer(LocalDate.of(2030, 1, 1));
    }

    protected Customer newCustomer(LocalDate licenseExpiresOn) {
        return customerRepository.save(new Customer("Cliente Teste", "00000000000", licenseExpiresOn));
    }

    protected ResultActions postReservation(Long vehicleId, Long customerId, LocalDateTime pickupAt,
                                            LocalDateTime returnDueAt) throws Exception {
        String body = """
                {"vehicleId": %d, "customerId": %d, "pickupAt": "%s", "returnDueAt": "%s"}
                """.formatted(vehicleId, customerId, pickupAt, returnDueAt);
        return mockMvc.perform(post("/rentals").contentType(MediaType.APPLICATION_JSON).content(body));
    }
}
