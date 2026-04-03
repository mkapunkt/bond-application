package com.mkapunkt.bonds.bondservice.application;

import com.mkapunkt.bonds.bondservice.application.UpdateBondResult.Accepted;
import com.mkapunkt.bonds.bondservice.application.UpdateBondResult.Rejected;
import com.mkapunkt.bonds.bondservice.domain.CorrelationId;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UpdateBondUseCase {

  private final UpdateBondTransactionalService updateBondTransactionalService;

  @Transactional
  public UpdateBondResult execute(String rawBondId, BigDecimal newPrice) {
    try {
      CorrelationId correlationId = updateBondTransactionalService.execute(rawBondId, newPrice);
      return new Accepted(correlationId.value());
    } catch (ConcurrentBondUpdateException concurrentBondUpdateException) {
      return new Rejected("Another update in progress", concurrentBondUpdateException);
    } catch (Exception e) {
      return new Rejected("Error occurred: " + e.getMessage(), e);
    }


  }
}
