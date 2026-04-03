package com.mkapunkt.bonds.bondservice.infrastructure.adapter.web;

import com.mkapunkt.bonds.bondservice.application.ConcurrentBondUpdateException;
import com.mkapunkt.bonds.bondservice.application.CreateBondService;
import com.mkapunkt.bonds.bondservice.application.UpdateBondResult;
import com.mkapunkt.bonds.bondservice.application.UpdateBondResult.Accepted;
import com.mkapunkt.bonds.bondservice.application.UpdateBondResult.Rejected;
import com.mkapunkt.bonds.bondservice.application.UpdateBondUseCase;
import com.mkapunkt.bonds.bondservice.domain.BondId;
import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.net.URI;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/bonds")
class RestBondAdapter {

  private final CreateBondService createBondService;
  private final UpdateBondUseCase updateBondUseCase;

  public record BondData(BigDecimal price) {}

  @PostMapping
  ResponseEntity<String> create(@RequestBody BondData bondData) {
    BondId bondId = createBondService.createBond(bondData.price());
    return ResponseEntity.ok(bondId.value());
  }

  @PutMapping(path = "/{bondId}")
  ResponseEntity<String> updateBond(
    @PathVariable("bondId") String bondId,
    @RequestBody BondData bondData,
    HttpServletRequest httpRequest
  ) {
    UpdateBondResult updateBondResult = updateBondUseCase.execute(bondId, bondData.price());
    URI uri = URI.create(httpRequest.getRequestURI());
    return switch (updateBondResult) {
      case Accepted(String correlationId) -> ResponseEntity.accepted().location(uri).body(correlationId);
      case Rejected(String reason, Exception ex) -> handleRejected(reason, ex);
    };
  }

  private ResponseEntity<String> handleRejected(String reason, Exception ex) {
    return switch (ex) {
      case ConcurrentBondUpdateException e -> ResponseEntity.status(HttpStatus.CONFLICT).build();
      default -> ResponseEntity.internalServerError().build();
    };

  }
}
