ALTER TABLE users
    ADD COLUMN clinic_id INT;

ALTER TABLE users
    ADD CONSTRAINT fk_users_clinic
        FOREIGN KEY (clinic_id) REFERENCES clinics(id)
            ON DELETE SET NULL;
