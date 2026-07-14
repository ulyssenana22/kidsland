DROP DATABASE IF EXISTS kidsland;
CREATE DATABASE kidsland;
USE kidsland;

CREATE TABLE customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    customer_type ENUM('guest', 'member') NOT NULL
);

CREATE TABLE member (
    member_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    member_type ENUM('regular', 'senior', 'child') NOT NULL,
    join_date DATE NOT NULL,
    CONSTRAINT fk_member_customer
        FOREIGN KEY (customer_id) REFERENCES customer(customer_id)
        ON DELETE CASCADE
);

CREATE TABLE employee (
    employee_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    hire_date DATE NOT NULL
);

CREATE TABLE ride (
    ride_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    type VARCHAR(50),
    min_height_cm INT,
    max_capacity INT,
    duration_minutes INT,
    base_price DECIMAL(10,2),
    status ENUM('active', 'maintenance', 'closed') DEFAULT 'active',
    image_path VARCHAR(255)
);

CREATE TABLE ride_availability (
    availability_id INT AUTO_INCREMENT PRIMARY KEY,
    ride_id INT NOT NULL,
    available_date DATE NOT NULL,
    time_slot TIME NOT NULL,
    available_spots INT NOT NULL,
    CONSTRAINT fk_availability_ride
        FOREIGN KEY (ride_id) REFERENCES ride(ride_id)
        ON DELETE CASCADE
);

CREATE TABLE booking (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    booking_date DATETIME NOT NULL,
    total_amount DECIMAL(10,2) NOT NULL,
    payment_status ENUM('pending', 'completed', 'cancelled') DEFAULT 'pending',
    CONSTRAINT fk_booking_customer
        FOREIGN KEY (customer_id) REFERENCES customer(customer_id)
        ON DELETE CASCADE
);

CREATE TABLE booking_item (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT NOT NULL,
    ride_id INT NOT NULL,
    ride_date DATE NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    discount_amount DECIMAL(10,2),
    subtotal DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_item_booking
        FOREIGN KEY (booking_id) REFERENCES booking(booking_id)
        ON DELETE CASCADE,
    CONSTRAINT fk_item_ride
        FOREIGN KEY (ride_id) REFERENCES ride(ride_id)
        ON DELETE CASCADE
);

CREATE TABLE discount (
    discount_id INT AUTO_INCREMENT PRIMARY KEY,
    member_type ENUM('regular', 'senior', 'child') NOT NULL,
    discount_percentage DECIMAL(5,2) NOT NULL,
    description VARCHAR(255),
    valid_from DATE NOT NULL,
    valid_to DATE NOT NULL
);

CREATE TABLE payment (
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT NOT NULL UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    payment_method ENUM('credit_card', 'debit_card', 'paypal') NOT NULL,
    payment_date DATETIME NOT NULL,
    status ENUM('success', 'failed', 'refunded'),
    CONSTRAINT fk_payment_booking
        FOREIGN KEY (booking_id) REFERENCES booking(booking_id)
        ON DELETE CASCADE
);

INSERT INTO customer (name, email, phone, customer_type) VALUES
('Paul Ekwenkou', 'paul@example.com', '0711111111', 'member'),
('Ana Martin', 'ana@example.com', '0722222222', 'member'),
('Tom Kelly', 'tom@example.com', '0733333333', 'member'),
('Sarah Guest', 'sarah.guest@example.com', '0744444444', 'guest'),
('John Guest', 'john.guest@example.com', '0755555555', 'guest'),
('Lina Guest', 'lina.guest@example.com', '0766666666', 'guest');

INSERT INTO member (customer_id, password_hash, member_type, join_date) VALUES
(1, '5600376e863d2f57a053518f324ad3840b0bc2348b573af281a7b7cbe7a228c6', 'regular', '2026-01-10'),
(2, '5600376e863d2f57a053518f324ad3840b0bc2348b573af281a7b7cbe7a228c6', 'senior', '2026-02-05'),
(3, '5600376e863d2f57a053518f324ad3840b0bc2348b573af281a7b7cbe7a228c6', 'child', '2026-03-12');

INSERT INTO employee (name, email, password_hash, role, hire_date) VALUES
('Admin User', 'admin@kidsland.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Manager', '2025-09-01'),
('Ride Manager', 'rides@kidsland.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Ride Manager', '2025-10-10'),
('Booking Agent', 'booking@kidsland.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Booking Agent', '2025-11-20'),
('Customer Agent', 'customers@kidsland.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Customer Service', '2026-01-15'),
('Report Analyst', 'reports@kidsland.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Analyst', '2026-02-01'),
('Discount Manager', 'discounts@kidsland.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', 'Discount Manager', '2026-03-01');

INSERT INTO ride (name, description, type, min_height_cm, max_capacity, duration_minutes, base_price, status, image_path) VALUES
('Roller Coaster', 'High speed thrill ride with loops and sharp turns.', 'Thrill', 120, 24, 3, 15.00, 'active', 'roller_coaster.png'),
('Bumper Cars', 'Family ride where visitors drive small electric cars.', 'Family', 90, 20, 5, 8.00, 'active', 'bumper_cars.png'),
('Water Slide', 'Fast water attraction for warm days.', 'Water', 100, 12, 2, 12.00, 'active', 'water_slide.png'),
('Carousel', 'Classic colourful ride for children and families.', 'Kids', 0, 30, 4, 6.00, 'active', 'carousel.png'),
('Ferris Wheel', 'Large observation wheel with a complete park view.', 'Family', 0, 40, 8, 10.00, 'active', 'ferris_wheel.png'),
('Haunted House', 'Indoor dark ride with scary effects.', 'Thrill', 110, 16, 6, 9.50, 'maintenance', 'haunted_house.png'),
('Mini Train', 'Slow train ride around the family area.', 'Kids', 0, 28, 7, 5.50, 'active', 'mini_train.png'),
('River Rapids', 'Water adventure ride with boats and waves.', 'Water', 105, 18, 6, 13.50, 'active', 'river_rapids.png');

INSERT INTO ride_availability (ride_id, available_date, time_slot, available_spots) VALUES
(1, '2026-07-02', '10:00:00', 24),
(2, '2026-07-02', '10:30:00', 20),
(3, '2026-07-02', '11:00:00', 12),
(4, '2026-07-02', '11:30:00', 30),
(5, '2026-07-02', '12:00:00', 40),
(7, '2026-07-02', '12:30:00', 28),
(8, '2026-07-02', '13:00:00', 18),
(1, '2026-07-03', '10:00:00', 20),
(2, '2026-07-03', '10:30:00', 18),
(3, '2026-07-03', '11:00:00', 10),
(4, '2026-07-03', '11:30:00', 25),
(5, '2026-07-03', '12:00:00', 35),
(7, '2026-07-03', '12:30:00', 22),
(8, '2026-07-03', '13:00:00', 15);

INSERT INTO discount (member_type, discount_percentage, description, valid_from, valid_to) VALUES
('regular', 10.00, 'Regular member discount', '2026-01-01', '2026-12-31'),
('senior', 20.00, 'Senior member discount', '2026-01-01', '2026-12-31'),
('child', 30.00, 'Child member discount', '2026-01-01', '2026-12-31'),
('regular', 12.00, 'Summer regular promotion', '2026-07-01', '2026-07-31'),
('senior', 22.00, 'Summer senior promotion', '2026-07-01', '2026-07-31'),
('child', 35.00, 'Summer child promotion', '2026-07-01', '2026-07-31');

INSERT INTO booking (customer_id, booking_date, total_amount, payment_status) VALUES
(1, '2026-06-25 10:00:00', 27.00, 'completed'),
(2, '2026-06-25 11:00:00', 12.80, 'completed'),
(3, '2026-06-25 14:00:00', 8.40, 'completed'),
(4, '2026-06-26 15:00:00', 15.00, 'pending'),
(5, '2026-06-26 16:00:00', 10.00, 'completed'),
(6, '2026-06-26 17:00:00', 6.00, 'cancelled');

INSERT INTO booking_item (booking_id, ride_id, ride_date, quantity, unit_price, discount_amount, subtotal) VALUES
(1, 1, '2026-07-02', 2, 15.00, 3.00, 27.00),
(2, 2, '2026-07-02', 2, 8.00, 3.20, 12.80),
(3, 3, '2026-07-02', 1, 12.00, 3.60, 8.40),
(4, 1, '2026-07-02', 1, 15.00, 0.00, 15.00),
(5, 5, '2026-07-03', 1, 10.00, 0.00, 10.00),
(6, 4, '2026-07-03', 1, 6.00, 0.00, 6.00);

INSERT INTO payment (booking_id, amount, payment_method, payment_date, status) VALUES
(1, 27.00, 'credit_card', '2026-06-25 10:05:00', 'success'),
(2, 12.80, 'debit_card', '2026-06-25 11:05:00', 'success'),
(3, 8.40, 'paypal', '2026-06-25 14:05:00', 'success'),
(4, 15.00, 'credit_card', '2026-06-26 15:05:00', 'failed'),
(5, 10.00, 'paypal', '2026-06-26 16:05:00', 'success'),
(6, 6.00, 'debit_card', '2026-06-26 17:05:00', 'refunded');

CREATE OR REPLACE VIEW v_popular_rides AS
SELECT r.ride_id, r.name, COALESCE(SUM(bi.quantity), 0) AS tickets_sold,
       COALESCE(SUM(bi.subtotal), 0) AS revenue
FROM ride r
LEFT JOIN booking_item bi ON r.ride_id = bi.ride_id
GROUP BY r.ride_id, r.name
ORDER BY tickets_sold DESC;

CREATE OR REPLACE VIEW v_revenue_by_day AS
SELECT DATE(payment_date) AS payment_day, COALESCE(SUM(amount), 0) AS revenue
FROM payment
WHERE status = 'success'
GROUP BY DATE(payment_date)
ORDER BY payment_day DESC;

CREATE OR REPLACE VIEW v_customer_activity AS
SELECT c.customer_id, c.name, c.email, c.customer_type,
       COUNT(b.booking_id) AS number_of_bookings,
       COALESCE(SUM(b.total_amount), 0) AS total_spent
FROM customer c
LEFT JOIN booking b ON c.customer_id = b.customer_id
GROUP BY c.customer_id, c.name, c.email, c.customer_type
ORDER BY total_spent DESC;
