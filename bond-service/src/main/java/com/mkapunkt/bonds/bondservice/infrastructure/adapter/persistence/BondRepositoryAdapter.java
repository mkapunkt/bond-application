package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import com.mkapunkt.bonds.bondservice.domain.Bond;
import com.mkapunkt.bonds.bondservice.domain.BondId;
import com.mkapunkt.bonds.bondservice.domain.BondRepositoryPort;
import com.mkapunkt.bonds.bondservice.domain.Version;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class BondRepositoryAdapter implements BondRepositoryPort {

  private final JpaBondRepository jpaBondRepository;

  @Override
  public Optional<Bond> findById(BondId bondId) {
    return jpaBondRepository.findByBondId(bondId.value()).map(this::toDomain);
  }

  @Override
  public void save(Bond bond) {
    jpaBondRepository.save(toEntity(bond));
  }

  private Bond toDomain(BondEntity e) {
    return new Bond(
        new BondId(e.getBondId()),
        e.getPrice(),
        e.getCurrentVersion() == null ? null : new Version(e.getCurrentVersion()));
  }

  private BondEntity toEntity(Bond bond) {
    BondEntity e = new BondEntity();
    e.setBondId(bond.getId().value());
    e.setPrice(bond.getPrice());
    e.setCurrentVersion(bond.getCurrentVersion() != null ? bond.getCurrentVersion().value() : null);
    return e;
  }
}
