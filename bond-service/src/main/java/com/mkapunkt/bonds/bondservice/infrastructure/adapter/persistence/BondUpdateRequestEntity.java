package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "bond_update_request")
public class BondUpdateRequestEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bond_id", unique = true)
    private String bondId;

    @Column(name = "correlation_id", unique = true)
    private String correlationId;

    private BigDecimal price;

    @Version
    private Long version;

    private String status;

    // getters/setters
}