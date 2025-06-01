ALTER TABLE clinics
    ADD COLUMN receptionist_id INT;

ALTER TABLE clinics
    ADD CONSTRAINT fk_clinic_receptionist
        FOREIGN KEY (receptionist_id)
            REFERENCES users(id)
            ON DELETE SET NULL;