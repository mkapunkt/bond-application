package com.mkapunkt.bonds.bondservice.domain;

import java.time.Instant;

public interface BondEvent {
    BondId bondId();
    Instant occurredAt();
    String eventType();
}