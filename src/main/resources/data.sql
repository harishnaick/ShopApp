-- =====================
-- Seed products
-- =====================

INSERT INTO products (id, name, price, description) VALUES
  (1, 'Wireless Mouse', 799.00, 'Ergonomic wireless mouse'),
  (2, 'Mechanical Keyboard', 2999.00, 'Blue switches mechanical keyboard'),
  (3, 'USB-C Cable', 199.00, 'Fast charging USB-C cable')
ON DUPLICATE KEY UPDATE name=name;

