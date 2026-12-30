package com.rotalivre.locacao.service;

import com.rotalivre.locacao.dto.CreateRentalRequest;
import com.rotalivre.locacao.entity.Customer;
import com.rotalivre.locacao.entity.Rental;
import com.rotalivre.locacao.entity.Vehicle;
import com.rotalivre.locacao.exception.BusinessRuleException;
import com.rotalivre.locacao.exception.ResourceNotFoundException;
import com.rotalivre.locacao.repository.RentalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class RentalService {

    private static final int MAX_DAYS = 30;

    private final RentalRepository rentalRepository;
    private final VehicleService vehicleService;
    private final CustomerService customerService;
    private final RentalPricing pricing;
    private final Clock clock;

    public RentalService(RentalRepository rentalRepository, VehicleService vehicleService,
                         CustomerService customerService, RentalPricing pricing, Clock clock) {
        this.rentalRepository = rentalRepository;
        this.vehicleService = vehicleService;
        this.customerService = customerService;
        this.pricing = pricing;
        this.clock = clock;
    }

    @Transactional
    public Rental reserve(CreateRentalRequest request) {
        Vehicle vehicle = vehicleService.findById(request.vehicleId());
        Customer customer = customerService.findById(request.customerId());
        LocalDateTime pickupAt = request.pickupAt();
        LocalDateTime returnDueAt = request.returnDueAt();

        if (!pickupAt.isAfter(LocalDateTime.now(clock))) {
            throw new BusinessRuleException("A retirada precisa ser no futuro.");
        }
        if (!returnDueAt.isAfter(pickupAt)) {
            throw new BusinessRuleException("A devolução precisa ser depois da retirada.");
        }
        if (pricing.chargedDays(pickupAt, returnDueAt) > MAX_DAYS) {
            throw new BusinessRuleException("A locação pode ter no máximo " + MAX_DAYS + " diárias.");
        }
        if (rentalRepository.existsOverlapping(vehicle.getId(), pickupAt, returnDueAt)) {
            throw new BusinessRuleException("O veículo já está reservado nesse período.");
        }

        BigDecimal amount = pricing.amountFor(vehicle.getDailyRate(), pickupAt, returnDueAt);
        return rentalRepository.save(new Rental(vehicle, customer, pickupAt, returnDueAt, amount));
    }

    public Rental findById(Long id) {
        return rentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Locação não encontrada."));
    }

    public List<Rental> findByCustomer(Long customerId) {
        customerService.findById(customerId);
        return rentalRepository.findByCustomerIdOrderByPickupAt(customerId);
    }
}
