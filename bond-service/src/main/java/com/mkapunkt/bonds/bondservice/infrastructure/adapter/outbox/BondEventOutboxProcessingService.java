package com.mkapunkt.bonds.bondservice.infrastructure.adapter.outbox;

import com.mkapunkt.bonds.bondservice.application.OutboxMessageStatus;
import com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence.BondEventOutboxJpaRepository;
import com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence.BondEventOutboxEntity;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Transactional
@Component
@RequiredArgsConstructor
class BondEventOutboxProcessingService {

  private final BondEventOutboxJpaRepository outboxRepository;

  public List<BondEventOutboxEntity> fetchAndMarkProcessing(int batchSize) {
    List<BondEventOutboxEntity> events = outboxRepository.fetchNewAndLockInBatch(batchSize);
    for (BondEventOutboxEntity event: events) {
      event.setStatus(OutboxMessageStatus.PROCESSING);
    }
    return outboxRepository.saveAll(events);
  }

  public void markPublished(List<BondEventOutboxEntity> events) {
    for (BondEventOutboxEntity event: events) {
      event.setStatus(OutboxMessageStatus.PUBLISHED);
    }
    outboxRepository.saveAll(events);
  }
}
