INSERT INTO categories (name, description) VALUES
 ('Electronics', 'Gadgets and devices'),
 ('Books', 'Printed and digital books'),
 ('Clothing', 'Apparel and accessories');

INSERT INTO products (name, description, price, stock, category_id, image_url, is_active)
VALUES
 ('Wireless Headphones', 'Noise cancelling over-ear', 199.99, 100, 1, null, true),
 ('USB-C Cable', 'Durable 1m cable', 9.99, 200, 1, null, true),
 ('Spring in Action', 'Spring guidebook', 49.99, 50, 2, null, true),
 ('T-Shirt', 'Cotton t-shirt', 19.99, 150, 3, null, true);

INSERT INTO users (email, password, full_name, role, is_active)
VALUES
 ('admin@shop.com', 'admin123', 'Admin User', 'ADMIN', true),
 ('customer@shop.com', 'cust123', 'Customer User', 'CUSTOMER', true);
