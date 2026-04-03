package com.mkapunkt.bonds.bondservice.domain;

public record Version(Long value) {

  public Version {
    if (value == null || value < 1) {
      throw new IllegalArgumentException();
    }
  }

  public Version next() {
    return new Version(this.value + 1);
  }

  public boolean isGreaterThan(Version other) {
    return this.value > other.value;
  }

}
