package com.mkapunkt.bonds.bondservice.application;

import com.mkapunkt.bonds.bondservice.domain.Bond;
import com.mkapunkt.bonds.bondservice.domain.BondId;
import com.mkapunkt.bonds.bondservice.domain.BondRepositoryPort;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Transactional
@Service
public class CreateBondService {

  private final BondRepositoryPort bondRepositoryPort;

  public BondId createBond(BigDecimal price) {
    Bond bond = new Bond(BondId.random(), price);
    bondRepositoryPort.save(bond);
    return bond.getId();
  }
}
