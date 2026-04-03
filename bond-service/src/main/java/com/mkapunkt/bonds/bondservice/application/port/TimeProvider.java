package com.mkapunkt.bonds.bondservice.application.port;

import java.time.Instant;

public interface TimeProvider {
    Instant now();
}