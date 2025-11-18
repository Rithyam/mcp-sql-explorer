INSERT INTO customers (name, email) VALUES
('Alice Singh', 'alice@example.com'),
('Bob Kumar', 'bob@example.com'),
('Cathy Roy', 'cathy@example.com');

INSERT INTO products (name, category, price) VALUES
('Widget A', 'Gadgets', 19.99),
('Widget B', 'Gadgets', 29.99),
('Gizmo', 'Accessories', 9.99);

INSERT INTO orders (customer_id, created_at) VALUES
(1, now() - interval '10 days'),
(2, now() - interval '5 days'),
(1, now());

INSERT INTO order_items (order_id, product_id, quantity, unit_price) VALUES
(1, 1, 2, 19.99),
(1, 3, 1, 9.99),
(2, 2, 1, 29.99),
(3, 1, 1, 19.99);