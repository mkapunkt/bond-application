package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import com.mkapunkt.bonds.bondservice.application.BondUpdateRequest;
import com.mkapunkt.bonds.bondservice.application.BondUpdateRequestRepositoryPort;
import com.mkapunkt.bonds.bondservice.application.ConcurrentBondUpdateException;
import com.mkapunkt.bonds.bondservice.domain.BondId;
import com.mkapunkt.bonds.bondservice.domain.CorrelationId;
import com.mkapunkt.bonds.bondservice.domain.Version;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class BondUpdateRequestRepositoryAdapter implements BondUpdateRequestRepositoryPort {

  private final JpaBondUpdateRequestRepository jpaBondUpdateRequestRepository;

  @Override
  public Optional<BondUpdateRequest> findByCorrelationId(CorrelationId id) {
    return jpaBondUpdateRequestRepository.findByCorrelationId(id.value()).map(this::toDomain);
  }

  @Override
  public void save(BondUpdateRequest request) {
    try {
      jpaBondUpdateRequestRepository.save(toEntity(request));
    } catch (DataIntegrityViolationException ex) {
      throw new ConcurrentBondUpdateException(request.getBondId().value());
    }
  }

  private BondUpdateRequest toDomain(BondUpdateRequestEntity e) {
    return new BondUpdateRequest(
        new CorrelationId(e.getCorrelationId()),
        new BondId(e.getBondId()),
        e.getPrice(),
        new Version(e.getVersion()),
        BondUpdateRequest.Status.valueOf(e.getStatus()));
  }

  private BondUpdateRequestEntity toEntity(BondUpdateRequest d) {
    BondUpdateRequestEntity e = new BondUpdateRequestEntity();
    e.setBondId(d.getBondId().value());
    e.setCorrelationId(d.getCorrelationId().value());
    e.setPrice(d.getPrice());
    e.setVersion(d.getVersion().value());
    e.setStatus(d.getStatus().name());
    return e;
  }
}
