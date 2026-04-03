package com.mkapunkt.bonds.bondservice.application;

import com.mkapunkt.bonds.bondservice.application.BondUpdateRequest.Status;
import com.mkapunkt.bonds.bondservice.application.port.BondEventOutboxPort;
import com.mkapunkt.bonds.bondservice.application.port.TimeProvider;
import com.mkapunkt.bonds.bondservice.domain.Bond;
import com.mkapunkt.bonds.bondservice.domain.BondId;
import com.mkapunkt.bonds.bondservice.domain.BondRepositoryPort;
import com.mkapunkt.bonds.bondservice.domain.BondUpdateRequestedEvent;
import com.mkapunkt.bonds.bondservice.domain.CorrelationId;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@Transactional
@RequiredArgsConstructor
public class UpdateBondTransactionalService {
  private final BondRepositoryPort bondRepositoryPort;
  private final BondUpdateRequestRepositoryPort bondUpdateRequestRepositoryPort;
  private final BondEventOutboxPort bondEventOutboxPort;
  private final TimeProvider timeProvider;

  @Transactional
  public CorrelationId execute(String rawBondId, BigDecimal newPrice) {
    BondId bondId = new BondId(rawBondId);
    Bond bond = bondRepositoryPort.findById(bondId).orElseThrow();
    BondUpdateRequestedEvent bondUpdateRequestedEvent =
        bond.requestUpdate(newPrice, timeProvider.now());

    BondUpdateRequest bondUpdateRequest =
        new BondUpdateRequest(
            bondUpdateRequestedEvent.correlationId(),
            bondUpdateRequestedEvent.bondId(),
            bondUpdateRequestedEvent.price(),
            bondUpdateRequestedEvent.version(),
            Status.PENDING);

    bondUpdateRequestRepositoryPort.save(bondUpdateRequest);
    bondEventOutboxPort.save(bondUpdateRequestedEvent);
    return bondUpdateRequestedEvent.correlationId();
  }
}
