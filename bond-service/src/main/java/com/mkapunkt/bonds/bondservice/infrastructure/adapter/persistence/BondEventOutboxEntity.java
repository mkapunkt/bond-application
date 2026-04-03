package com.mkapunkt.bonds.bondservice.infrastructure.adapter.persistence;

import com.mkapunkt.bonds.bondservice.application.OutboxMessageStatus;
import jakarta.persistence.*;
import java.util.Objects;
import lombok.Data;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@Data
@Entity
@Table(schema = "bonds", name = "bond_event")
public class BondEventOutboxEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "bond_id", nullable = false)
    private String bondId;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String payload;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OutboxMessageStatus status;

  public BondEventOutboxEntity(String bondId, String payload) {
    this.bondId = bondId;
    this.payload = payload;
    this.status = OutboxMessageStatus.NEW;
  }

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass())
      return false;
    BondEventOutboxEntity that = (BondEventOutboxEntity) o;
    return Objects.equals(id, that.id);
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }

  // NEW / SENT

    // getters/setters
}