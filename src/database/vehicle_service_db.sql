CREATE DATABASE IF NOT EXISTS vehicle_service_db;
USE vehicle_service_db;

DROP TABLE IF EXISTS service_booking;

CREATE TABLE service_booking (
    booking_id           INT          NOT NULL AUTO_INCREMENT,
    customer_id          VARCHAR(20)  NOT NULL,
    customer_name        VARCHAR(100) NOT NULL,
    phone_number         VARCHAR(20)  NOT NULL,
    vehicle_registration VARCHAR(20)  NOT NULL,
    vehicle_model        VARCHAR(100) NOT NULL,
    service_type         VARCHAR(50)  NOT NULL,
    appointment_date     DATE         NOT NULL,
    appointment_time     VARCHAR(10)  NOT NULL,
    PRIMARY KEY (booking_id)
);

-- One sample row so "View Bookings" shows something on first run
INSERT INTO service_booking
    (customer_id, customer_name, phone_number, vehicle_registration,
     vehicle_model, service_type, appointment_date, appointment_time)
VALUES
    (1001, 'Jane Smith', 4165551234, 'ABCD123',
     'Toyota Corolla', 'Oil Change', '2027-01-15', '09:30');

SELECT * FROM service_booking;