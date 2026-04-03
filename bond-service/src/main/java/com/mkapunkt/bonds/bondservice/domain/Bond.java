package com.mkapunkt.bonds.bondservice.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
import lombok.Getter;

@Getter
public class Bond {

  private final BondId id;
  private BigDecimal price;
  private Version currentVersion;

  private final List<BondEvent> events = new ArrayList<>();

  public Bond(BigDecimal price) {
    this(BondId.random(), price);
  }

  public Bond(BondId id, BigDecimal price) {
    this(id, price, new Version(1L));
  }

  public Bond(BondId id, BigDecimal price, Version currentVersion) {
    this.id = id;
    this.price = price;
    this.currentVersion = currentVersion;
  }

  public BondUpdateRequestedEvent requestUpdate(BigDecimal newPrice, Instant requestedAt) {
    Version nextVersion = currentVersion == null ? new Version(1L) : currentVersion.next();
    CorrelationId correlationId = CorrelationId.random();
    return new BondUpdateRequestedEvent(correlationId, id, newPrice, nextVersion, requestedAt);

  }

  public void applyUpdate(BigDecimal price, Version version) {
    if (version.isGreaterThan(currentVersion)) {
      this.price = price;
      this.currentVersion = version;
    }
  }
}
