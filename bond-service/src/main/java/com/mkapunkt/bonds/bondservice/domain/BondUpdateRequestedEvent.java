package com.mkapunkt.bonds.bondservice.domain;


import java.math.BigDecimal;
import java.time.Instant;

public record BondUpdateRequestedEvent(
        CorrelationId correlationId,
        BondId bondId,
        BigDecimal price,
        Version version,
        Instant occurredAt
) implements BondEvent {

  @Override
  public String eventType() {
    return "BOND_UPDATE_REQUESTED";
  }
}