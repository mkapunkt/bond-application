package com.mkapunkt.bonds.smcservice;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedEventRepository extends JpaRepository<ProcessedEventEntity, Long> {
  Optional<ProcessedEventEntity> findByCorrelationId(String correlationId);
}
