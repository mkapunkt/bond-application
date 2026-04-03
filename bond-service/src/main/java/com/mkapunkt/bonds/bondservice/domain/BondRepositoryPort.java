package com.mkapunkt.bonds.bondservice.domain;

import java.util.Optional;

public interface BondRepositoryPort {
    Optional<Bond> findById(BondId id);
    void save(Bond bond);
}