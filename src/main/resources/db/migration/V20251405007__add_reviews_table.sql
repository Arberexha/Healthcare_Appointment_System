CREATE TABLE reviews (
                         id SERIAL PRIMARY KEY,
                         appointment_id INTEGER REFERENCES appointments(id) ON DELETE CASCADE,
                         rating INTEGER CHECK (rating BETWEEN 1 AND 5),
                         comment TEXT
);