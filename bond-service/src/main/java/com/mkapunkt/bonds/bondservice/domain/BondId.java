package com.mkapunkt.bonds.bondservice.domain;

import java.util.UUID;

public record BondId(String value) {

  public static BondId random() {
    return new BondId(UUID.randomUUID().toString());
  }

  public BondId {
    if (value == null) {
      throw new IllegalArgumentException();
    }
  }
}
