CREATE TABLE doctors
(
    id           SERIAL PRIMARY KEY,
    full_name    VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL UNIQUE,
    phone_number VARCHAR(20),
    specialty_id INTEGER REFERENCES specialties (id),
    clinic_id    INTEGER REFERENCES clinics (id),
    available    BOOLEAN DEFAULT TRUE
);