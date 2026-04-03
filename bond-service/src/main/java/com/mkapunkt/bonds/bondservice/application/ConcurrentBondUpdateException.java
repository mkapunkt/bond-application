package com.mkapunkt.bonds.bondservice.application;

public class ConcurrentBondUpdateException extends RuntimeException {
  public ConcurrentBondUpdateException(String message) {
    super(message);
  }
}
