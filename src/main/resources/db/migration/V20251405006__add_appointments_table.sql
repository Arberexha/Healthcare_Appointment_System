CREATE TABLE appointments
(
    id               SERIAL PRIMARY KEY,
    patient_id       INTEGER REFERENCES users (id),
    doctor_id        INTEGER REFERENCES doctors (id),
    clinic_id        INTEGER REFERENCES clinics (id),
    appointment_date TIMESTAMP NOT NULL,
    status           VARCHAR(50) DEFAULT 'pending',
    notes            TEXT
);