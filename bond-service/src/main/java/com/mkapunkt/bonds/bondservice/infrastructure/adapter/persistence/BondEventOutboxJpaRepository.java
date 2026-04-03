package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BondEventOutboxJpaRepository extends JpaRepository<BondEventOutboxEntity, String> {

  @Query(value = """
    SELECT * FROM bonds.bond_event
    WHERE status = 'NEW'
    ORDER BY created_at
  """, nativeQuery = true)
  List<BondEventOutboxEntity> fetchNewAndLockInBatch(@Param("batchSize") int batchSize);
}