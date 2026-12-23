ALTER TABLE passenger
    ADD email VARCHAR(255) NULL;

ALTER TABLE passenger
    ADD password VARCHAR(255) NULL;

ALTER TABLE passenger
    ADD phone_number VARCHAR(255) NULL;

UPDATE passenger
SET email = CONCAT('user', id, '@placeholder.com')
WHERE email IS NULL;

UPDATE passenger
SET password = 'changeme'
WHERE password IS NULL;

UPDATE passenger
SET phone_number = '0000000000'
WHERE phone_number IS NULL;

UPDATE passenger
SET name = CONCAT('Passenger ', id)
WHERE name IS NULL;

ALTER TABLE passenger
    MODIFY email VARCHAR(255) NOT NULL;

ALTER TABLE passenger
    MODIFY password VARCHAR(255) NOT NULL;

ALTER TABLE passenger
    MODIFY phone_number VARCHAR(255) NOT NULL;

ALTER TABLE passenger
    MODIFY name VARCHAR(255) NOT NULL;