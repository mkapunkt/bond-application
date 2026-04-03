package com.mkapunkt.bonds.smcservice;

import java.math.BigDecimal;
import java.time.Instant;

public record BondUpdateRequest(
  String eventType,
  String correlationId,
  String bondId,
  BigDecimal price,
  Long version,
  Instant occurredAt
) {}
