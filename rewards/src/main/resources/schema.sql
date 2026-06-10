CREATE TABLE IF NOT EXISTS customer (
    id   BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE IF NOT EXISTS transaction (
    id          BIGINT PRIMARY KEY AUTO_INCREMENT,
    customer_id BIGINT NOT NULL,
    amount      DOUBLE NOT NULL,
    txn_date    DATE   NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customer(id)
);