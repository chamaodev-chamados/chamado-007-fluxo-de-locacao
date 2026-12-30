package com.rotalivre.locacao.service;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class RentalPricingTest {

    private static final LocalDateTime START = LocalDateTime.of(2027, 3, 15, 10, 0);

    private final RentalPricing pricing = new RentalPricing();

    @Test
    void chargedDays_shouldCountExactPeriodsOf24Hours() {
        assertThat(pricing.chargedDays(START, START.plusDays(2))).isEqualTo(2);
    }

    @Test
    void chargedDays_shouldCountStartedPeriodAsFullDay() {
        assertThat(pricing.chargedDays(START, START.plusDays(2).plusSeconds(1))).isEqualTo(3);
    }

    @Test
    void chargedDays_shouldChargeAtLeastOneDay() {
        assertThat(pricing.chargedDays(START, START.plusMinutes(30))).isEqualTo(1);
    }
}
