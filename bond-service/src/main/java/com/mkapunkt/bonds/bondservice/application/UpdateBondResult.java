package com.mkapunkt.bonds.bondservice.application;

public sealed interface UpdateBondResult permits UpdateBondResult.Accepted, UpdateBondResult.Rejected {

  record Accepted(String correlationId) implements UpdateBondResult {}
  record Rejected(String reason, Exception exception) implements UpdateBondResult {}
}
