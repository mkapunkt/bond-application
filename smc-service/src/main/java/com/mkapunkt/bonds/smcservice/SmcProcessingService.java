package com.mkapunkt.bonds.smcservice;

import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
class SmcProcessingService {

  private final ProcessedEventRepository processedEventRepository;

  @Transactional
  BondUpdateResponse process(BondUpdateRequest bondUpdateRequest) {
    String correlationId = bondUpdateRequest.correlationId();
    Optional<ProcessedEventEntity> maybeProcessedEvent = processedEventRepository.findByCorrelationId(correlationId);
    if (maybeProcessedEvent.isEmpty()) {
      ProcessedEventStatus status = resolveStatus(bondUpdateRequest.price());
      ProcessedEventEntity processedEventEntity = new ProcessedEventEntity(null, correlationId, status);
      try {
        processedEventEntity = processedEventRepository.save(processedEventEntity);
        return new BondUpdateResponse(processedEventEntity.getCorrelationId(), String.valueOf(processedEventEntity.getStatus()));
      } catch (DataIntegrityViolationException e) {
        return processedEventRepository
          .findByCorrelationId(correlationId)
          .map(entity -> new BondUpdateResponse(correlationId, String.valueOf(entity.getStatus())))
          .orElseThrow(NoSuchElementException::new);
      }
    } else {
      var event = maybeProcessedEvent.get();
      return new BondUpdateResponse(correlationId, String.valueOf(event.getStatus()));
    }

  }

  private ProcessedEventStatus resolveStatus(BigDecimal price) {
    if (price.compareTo(new BigDecimal("100")) > 0) {
      return ProcessedEventStatus.REJECTED;
    } else {
      return ProcessedEventStatus.APPROVED;
    }
  }

}
