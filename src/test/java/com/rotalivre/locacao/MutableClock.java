package com.rotalivre.locacao;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

/** Relógio controlado pelos testes. */
public class MutableClock extends Clock {

    private final ZoneId zone;
    private Instant instant = Instant.EPOCH;

    public MutableClock(ZoneId zone) {
        this.zone = zone;
    }

    public void setTo(LocalDateTime dateTime) {
        this.instant = dateTime.atZone(zone).toInstant();
    }

    @Override
    public ZoneId getZone() {
        return zone;
    }

    @Override
    public Clock withZone(ZoneId otherZone) {
        return Clock.fixed(instant, otherZone);
    }

    @Override
    public Instant instant() {
        return instant;
    }
}
