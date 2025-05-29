CREATE TABLE doctors
(
    id           SERIAL PRIMARY KEY,
    user_id      INTEGER NOT NULL UNIQUE REFERENCES users(id),
    phone_number VARCHAR(20),
    specialty_id INTEGER REFERENCES specialties (id),
    clinic_id    INTEGER REFERENCES clinics (id),
    available    BOOLEAN DEFAULT TRUE
);
