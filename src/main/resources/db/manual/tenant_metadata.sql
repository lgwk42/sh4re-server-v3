CREATE TABLE tenant_metadata (
    tenant_id        VARCHAR(50) PRIMARY KEY,

    db_host          VARCHAR(255) NOT NULL,
    db_port          INTEGER      NOT NULL DEFAULT 5432,
    db_name          VARCHAR(100) NOT NULL,

    db_username      VARCHAR(100) NOT NULL,
    db_password_enc  VARCHAR(255) NOT NULL,

    created_at       TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
