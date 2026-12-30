package com.rotalivre.locacao.controller;

import com.rotalivre.locacao.dto.CreateRentalRequest;
import com.rotalivre.locacao.dto.RentalResponse;
import com.rotalivre.locacao.service.RentalService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RentalResponse reserve(@Valid @RequestBody CreateRentalRequest request) {
        return RentalResponse.from(rentalService.reserve(request));
    }

    @GetMapping("/{id}")
    public RentalResponse findById(@PathVariable Long id) {
        return RentalResponse.from(rentalService.findById(id));
    }

    @GetMapping
    public List<RentalResponse> findByCustomer(@RequestParam Long customerId) {
        return rentalService.findByCustomer(customerId).stream().map(RentalResponse::from).toList();
    }
}
