-- Conceptual PostgreSQL schema for an order-management bounded context.
CREATE TABLE customer_order (
    order_id UUID PRIMARY KEY,
    customer_id VARCHAR(80) NOT NULL,
    channel VARCHAR(20) NOT NULL CHECK (channel IN ('web', 'store')),
    status VARCHAR(30) NOT NULL,
    currency CHAR(3) NOT NULL,
    idempotency_key VARCHAR(120) UNIQUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE order_line (
    order_line_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    order_id UUID NOT NULL REFERENCES customer_order(order_id),
    sku VARCHAR(80) NOT NULL,
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(12,2) NOT NULL CHECK (unit_price >= 0)
);

CREATE TABLE order_status_history (
    history_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    order_id UUID NOT NULL REFERENCES customer_order(order_id),
    status VARCHAR(30) NOT NULL,
    changed_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    reason VARCHAR(250)
);

CREATE INDEX idx_order_customer_created
    ON customer_order(customer_id, created_at DESC);
CREATE INDEX idx_order_line_order
    ON order_line(order_id);
