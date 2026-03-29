CREATE TABLE customers
(
    id              BIGINT       NOT NULL,
    name            VARCHAR(255) NOT NULL,
    email           VARCHAR(255) NOT NULL,
    document_number VARCHAR(255),
    CONSTRAINT pk_customers PRIMARY KEY (id)
);