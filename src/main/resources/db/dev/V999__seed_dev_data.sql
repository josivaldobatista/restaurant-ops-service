INSERT INTO products (name, description, price, active, created_at, updated_at)
VALUES
    ('X-Burger', 'Hambúrguer artesanal com queijo', 29.90, true, NOW(), NOW()),
    ('X-Bacon', 'Hambúrguer artesanal com bacon', 34.90, true, NOW(), NOW()),
    ('Batata Frita', 'Porção individual de batata frita', 14.50, true, NOW(), NOW()),
    ('Coca-Cola Lata', 'Refrigerante lata 350ml', 6.50, true, NOW(), NOW())
    ON CONFLICT (LOWER(name)) DO NOTHING;

INSERT INTO service_tables (table_number, capacity, status, created_at, updated_at)
VALUES
    (1, 4, 'AVAILABLE', NOW(), NOW()),
    (2, 4, 'AVAILABLE', NOW(), NOW()),
    (3, 6, 'AVAILABLE', NOW(), NOW()),
    (4, 2, 'AVAILABLE', NOW(), NOW())
    ON CONFLICT (table_number) DO NOTHING;

INSERT INTO orders (service_table_id, status, total_amount, created_at, updated_at)
VALUES
    (1, 'OPEN', 59.80, NOW(), NOW());

INSERT INTO order_items (
    order_id,
    product_id,
    product_name,
    unit_price,
    quantity,
    total_price
)
SELECT
    o.id,
    p.id,
    p.name,
    p.price,
    2,
    p.price * 2
FROM orders o
         JOIN products p ON p.name = 'X-Burger'
WHERE o.service_table_id = 1
  AND o.status = 'OPEN'
  AND NOT EXISTS (
    SELECT 1
    FROM order_items oi
    WHERE oi.order_id = o.id
      AND oi.product_name = 'X-Burger'
);