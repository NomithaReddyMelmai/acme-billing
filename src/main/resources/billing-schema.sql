CREATE TABLE IF NOT EXISTS invoices (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    order_id    INT            NOT NULL,
    customer    VARCHAR(100)   NOT NULL,
    subtotal    DECIMAL(10, 2) NOT NULL,
    tax         DECIMAL(10, 2) NOT NULL,
    total       DECIMAL(10, 2) NOT NULL,
    status      VARCHAR(10)    NOT NULL,
    created_at  TIMESTAMP      DEFAULT CURRENT_TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS payments (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id  INT            NOT NULL UNIQUE REFERENCES invoices (id),
    amount      DECIMAL(10, 2) NOT NULL,
    method      VARCHAR(20)    NOT NULL,
    paid_at     TIMESTAMP      DEFAULT CURRENT_TIMESTAMP NOT NULL
);
