package com.mkapunkt.bonds.bondservice.application;

import com.mkapunkt.bonds.bondservice.domain.BondId;
import com.mkapunkt.bonds.bondservice.domain.CorrelationId;
import com.mkapunkt.bonds.bondservice.domain.Version;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class BondUpdateRequest {

    public enum Status {
        PENDING, APPROVED, REJECTED, IGNORED
    }

    private final CorrelationId correlationId;
    private final BondId bondId;
    private final BigDecimal price;
    private final Version version;

    private Status status;

    public BondUpdateRequest(CorrelationId correlationId,
                             BondId bondId,
                             BigDecimal price,
                             Version version,
                             Status status) {
        this.correlationId = correlationId;
        this.bondId = bondId;
        this.price = price;
        this.version = version;
        this.status = status;
    }

    public void approve() { status = Status.APPROVED; }
    public void reject() { status = Status.REJECTED; }
    public void ignore() { status = Status.IGNORED; }

}