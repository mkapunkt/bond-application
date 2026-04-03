package com.mkapunkt.bonds.smcservice;

public record BondUpdateResponse(
  String correlationId,
  String status
) {}
