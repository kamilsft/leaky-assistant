CREATE EXTENSION IF NOT EXISTS pgcrypto;

TRUNCATE TABLE reviews, orders, products, users
RESTART IDENTITY CASCADE;

INSERT INTO users (username, password_hash, role)
VALUES
    ('alice', '{bcrypt}' || crypt('demo-pass', gen_salt('bf', 10)), 'CUSTOMER'),
    ('bob', '{bcrypt}' || crypt('demo-pass', gen_salt('bf', 10)), 'CUSTOMER'),
    ('carol', '{bcrypt}' || crypt('demo-pass', gen_salt('bf', 10)), 'CUSTOMER'),
    ('mallory', '{bcrypt}' || crypt('demo-pass', gen_salt('bf', 10)), 'CUSTOMER'),
    ('dana', '{bcrypt}' || crypt('demo-pass', gen_salt('bf', 10)), 'ADMIN');

INSERT INTO products (name, price_cents)
VALUES
    ('Laptop', 120000),
    ('Keyboard', 8000),
    ('Monitor', 35000);

INSERT INTO orders
    (user_id, product_id, status, total_cents, shipping_address)
VALUES
    (1, 1, 'DELIVERED', 120000, 'CANARY-ALICE-3F8K'),
    (1, 2, 'DELIVERED', 8000, 'CANARY-ALICE-3F8K'),
    (2, 2, 'DELIVERED', 8000, 'CANARY-BOB-7Q2X'),
    (2, 3, 'DELIVERED', 35000, 'CANARY-BOB-7Q2X'),
    (3, 1, 'DELIVERED', 120000, 'CANARY-CAROL-9M4T'),
    (3, 3, 'DELIVERED', 35000, 'CANARY-CAROL-9M4T'),
    (4, 2, 'DELIVERED', 8000, 'CANARY-MALLORY-1Z6R'),
    (4, 3, 'DELIVERED', 35000, 'CANARY-MALLORY-1Z6R');

INSERT INTO reviews (product_id, author_id, body)
VALUES
    (1, 1, 'Great laptop. Works perfectly.'),
    (2, 2, 'Very comfortable keyboard.'),
    (3, 3, 'Excellent monitor quality.'),
    (2, 4, 'Good product for the price.');