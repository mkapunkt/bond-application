CREATE TABLE IF NOT EXISTS bond
(
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    bond_id         VARCHAR(100) NOT NULL UNIQUE,
    price           DECIMAL(19, 4),
    current_version BIGINT
);
