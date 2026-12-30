package com.rotalivre.locacao.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

@Configuration
public class ClockConfig {

    @Bean
    public Clock clock(@Value("${rotalivre.time-zone}") ZoneId timeZone) {
        return Clock.system(timeZone);
    }
}
