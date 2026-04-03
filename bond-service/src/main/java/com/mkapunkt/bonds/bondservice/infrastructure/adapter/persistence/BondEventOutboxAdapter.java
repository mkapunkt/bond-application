package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import com.mkapunkt.bonds.bondservice.application.port.BondEventOutboxPort;
import com.mkapunkt.bonds.bondservice.domain.BondUpdateRequestedEvent;
import com.mkapunkt.bonds.bondservice.domain.BondEvent;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class BondEventOutboxAdapter implements BondEventOutboxPort {

  private final BondEventOutboxJpaRepository bondEventOutboxJpaRepository;
  private final ObjectMapper objectMapper;

  @Override
  public void save(BondEvent event) {

    Object payload = switch (event) {
      case BondUpdateRequestedEvent bondUpdateRequestedEvent -> handleBondUpdate(bondUpdateRequestedEvent);
      default -> handleDefault(event);
    };

    try {
      String payloadContent = objectMapper.writeValueAsString(payload);
      BondEventOutboxEntity bondEventOutboxEntity = new BondEventOutboxEntity(event.bondId().value(), payloadContent);
      bondEventOutboxJpaRepository.save(bondEventOutboxEntity);
    } catch (JsonProcessingException e) {
      throw new RuntimeException(e);
    }

  }

   record BondUpdateRequestedPayload(
     String eventType,
    String correlationId,
    String bondId,
    BigDecimal price,
    Long version,
    Instant occurredAt
  ) {}

  record DefaultPayload(String bondId, Instant occurredAt, String eventType) {}

  private Object handleDefault(BondEvent event) {
    return new DefaultPayload(event.bondId().value(), event.occurredAt(), event.eventType());
  }

  private Object handleBondUpdate(BondUpdateRequestedEvent event) {
    return new BondUpdateRequestedPayload(event.eventType(),
      event.correlationId().value(), event.bondId().value(),
      event.price(), event.version().value(), event.occurredAt()
    );
  }
}
