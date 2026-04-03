package com.mkapunkt.bonds.bondservice.application;

import com.mkapunkt.bonds.bondservice.domain.CorrelationId;
import java.util.Optional;

public interface BondUpdateRequestRepositoryPort {
    Optional<BondUpdateRequest> findByCorrelationId(CorrelationId id);
    void save(BondUpdateRequest request);
}