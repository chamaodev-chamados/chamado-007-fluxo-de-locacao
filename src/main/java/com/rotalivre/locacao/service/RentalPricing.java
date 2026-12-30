package com.rotalivre.locacao.service;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class RentalPricing {

    private static final long SECONDS_PER_DAY = Duration.ofDays(1).toSeconds();

    /** Cada período de 24 horas, completo ou iniciado, conta como uma diária. Mínimo de uma. */
    public long chargedDays(LocalDateTime start, LocalDateTime end) {
        long seconds = Duration.between(start, end).toSeconds();
        return Math.max(1, Math.ceilDiv(seconds, SECONDS_PER_DAY));
    }

    public BigDecimal amountFor(BigDecimal dailyRate, LocalDateTime start, LocalDateTime end) {
        return dailyRate.multiply(BigDecimal.valueOf(chargedDays(start, end)));
    }
}
