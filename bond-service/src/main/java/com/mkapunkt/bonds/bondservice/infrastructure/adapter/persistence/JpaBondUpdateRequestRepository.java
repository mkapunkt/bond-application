package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JpaBondUpdateRequestRepository
        extends JpaRepository<BondUpdateRequestEntity, Long> {

    Optional<BondUpdateRequestEntity> findByCorrelationId(String correlationId);
}