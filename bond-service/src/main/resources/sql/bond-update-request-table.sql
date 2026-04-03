CREATE TABLE IF NOT EXISTS bond_update_request
(
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    bond_id        VARCHAR(100) NOT NULL,
    correlation_id VARCHAR(100) NOT NULL,
    price          DECIMAL(19, 4),
    version        BIGINT       NOT NULL,
    status         VARCHAR(20)  NOT NULL,

    pending_flag   TINYINT AS (
        CASE WHEN status = 'PENDING' THEN 1 ELSE NULL END
    ) STORED,

    CONSTRAINT fk_bond FOREIGN KEY (bond_id) REFERENCES bond (bond_id)
);

CREATE UNIQUE INDEX bond_pending_update ON bond_update_request (bond_id, pending_flag);

CREATE INDEX idx_correlation_id ON bond_update_request (correlation_id);