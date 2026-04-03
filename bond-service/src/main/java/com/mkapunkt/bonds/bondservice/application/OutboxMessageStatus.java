package com.mkapunkt.bonds.bondservice.application;

public enum OutboxMessageStatus {
  NEW,
  PROCESSING,
  PUBLISHED,
  FAILED
}
