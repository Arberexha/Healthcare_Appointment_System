CREATE TABLE activity_notification (
                                       id BIGSERIAL PRIMARY KEY,
                                       type VARCHAR(50) NOT NULL,
                                       message TEXT NOT NULL,
                                       seen BOOLEAN NOT NULL DEFAULT FALSE,
                                       timestamp TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                                       recipient_id BIGINT,
                                       appointment_id INT,

                                       CONSTRAINT fk_notification_recipient FOREIGN KEY (recipient_id)
                                           REFERENCES users(id) ON DELETE SET NULL,

                                       CONSTRAINT fk_notification_appointment FOREIGN KEY (appointment_id)
                                           REFERENCES appointments(id) ON DELETE CASCADE
);
