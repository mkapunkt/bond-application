package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaBondRepository extends JpaRepository<BondEntity, Long> {

  Optional<BondEntity> findByBondId(String bondId);
}