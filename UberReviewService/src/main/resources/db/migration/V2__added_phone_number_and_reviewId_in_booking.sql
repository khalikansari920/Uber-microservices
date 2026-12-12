ALTER TABLE booking
    DROP FOREIGN KEY FKh1stionm0jgsyfg7fv98trhjj;

ALTER TABLE booking_review
    ADD booking_id BIGINT NULL;

ALTER TABLE booking_review
    MODIFY booking_id BIGINT NOT NULL;

ALTER TABLE driver
    ADD phone_number VARCHAR(255) NULL;

ALTER TABLE passenger_review
    ADD rating DOUBLE NULL;

ALTER TABLE passenger_review
    MODIFY rating DOUBLE NOT NULL;

ALTER TABLE booking_review
    ADD CONSTRAINT uc_booking_review_booking UNIQUE (booking_id);

ALTER TABLE booking_review
    ADD CONSTRAINT FK_BOOKING_REVIEW_ON_BOOKING FOREIGN KEY (booking_id) REFERENCES booking (id);

DROP TABLE bookingreview;

ALTER TABLE booking
    DROP COLUMN review_id;

ALTER TABLE booking
    DROP COLUMN bookstatus;

ALTER TABLE booking
    ADD bookstatus VARCHAR(255) NULL;