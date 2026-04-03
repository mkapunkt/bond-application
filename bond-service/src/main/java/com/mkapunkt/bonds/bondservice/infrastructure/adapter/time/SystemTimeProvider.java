package com.mkapunkt.bonds.bondservice.infrastructure.adapter.time;

import com.mkapunkt.bonds.bondservice.application.port.TimeProvider;
import java.time.Instant;
import org.springframework.stereotype.Component;

@Component
public class SystemTimeProvider implements TimeProvider {

  @Override
  public Instant now() {
    return Instant.now();
  }
}
