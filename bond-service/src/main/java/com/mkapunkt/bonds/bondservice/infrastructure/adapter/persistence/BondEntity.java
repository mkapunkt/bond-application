package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(schema = "bonds", name = "bond")
public class BondEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "bond_id")
  private String bondId;

  private BigDecimal price;

  @Column(name = "current_version")
  private Long currentVersion;
}
