CREATE DATABASE IF NOT EXISTS simple_hotel;
USE simple_hotel;

CREATE TABLE bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(100) NOT NULL,
    room_number INT NOT NULL,
    phone VARCHAR(20) NOT NULL
);
