USE smc;
CREATE TABLE IF NOT EXISTS smc.smc_processed_event (
    id  BIGINT AUTO_INCREMENT PRIMARY KEY,
    correlation_id VARCHAR(255) NOT NULL,
    status VARCHAR(32) NOT NULL,

    CONSTRAINT uk_smc_processed_event_correlation_id
    UNIQUE (correlation_id),

    CONSTRAINT chk_smc_processed_event_status
    CHECK (status IN ('APPROVED', 'REJECTED'))
    );
