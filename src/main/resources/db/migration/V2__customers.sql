-- [MOCK LLM] Customers with a case-insensitively unique email (BR-001).
CREATE TABLE customers (
    id               UUID PRIMARY KEY,
    name             VARCHAR(200) NOT NULL,
    email            VARCHAR(320) NOT NULL,
    email_normalized VARCHAR(320) NOT NULL,
    created_at       TIMESTAMP WITH TIME ZONE NOT NULL,
    version          BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT uq_customers_email UNIQUE (email_normalized)
);
