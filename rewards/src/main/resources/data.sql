INSERT INTO customer (id, name) VALUES (101, 'Seshadri');
INSERT INTO customer (id, name) VALUES (102, 'Raju');
INSERT INTO customer (id, name) VALUES (103, 'Priya');

-- Seshadri transactions
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (101, 120.00, '2026-04-10');
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (101, 75.00,  '2026-04-22');
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (101, 30.00,  '2026-05-05');
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (101, 200.00, '2026-06-01');

-- Raju transactions
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (102, 60.00,  '2026-04-15');
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (102, 110.00, '2026-05-20');
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (102, 250.00, '2026-06-05');

-- Priya transactions
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (103, 45.00,  '2026-04-08');
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (103, 95.00,  '2026-05-12');
INSERT INTO transaction (customer_id, amount, txn_date) VALUES (103, 180.00, '2026-06-08');