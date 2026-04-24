INSERT INTO users (email, password, name, role) VALUES 
('admin@ecommerce.com', 'admin_pass', 'Admin User', 'ROLE_ADMIN'),
('user@ecommerce.com', 'user_pass', 'Test User', 'ROLE_USER');

INSERT INTO categories (name, description) VALUES 
('Electronics', 'Electronic devices and accessories'),
('Clothing', 'Apparel and fashion items');

INSERT INTO products (name, description, price, stock, category_id) VALUES 
('Wireless Headphones', 'High quality wireless headphones', 99.99, 100, 1),
('USB-C Cable', 'Durable USB-C charging cable', 19.99, 50, 1);
