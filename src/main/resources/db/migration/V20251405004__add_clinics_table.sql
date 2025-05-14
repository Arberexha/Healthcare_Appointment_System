CREATE TABLE clinics
(
    id           SERIAL PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    address      TEXT,
    phone_number VARCHAR(20)
);