package com.mkapunkt.bonds.bondservice.application.port;

import com.mkapunkt.bonds.bondservice.domain.BondEvent;

public interface BondEventOutboxPort {
    void save(BondEvent event);

}
