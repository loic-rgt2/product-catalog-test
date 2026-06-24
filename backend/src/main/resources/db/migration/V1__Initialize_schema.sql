CREATE TABLE product (
    id BIGSERIAL PRIMARY KEY,
    reference VARCHAR(50) NOT NULL UNIQUE,
    name TEXT NOT NULL,
    description TEXT,
    price NUMERIC(12, 2) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    stock INTEGER NOT NULL
);

CREATE TABLE author (
    id BIGSERIAL PRIMARY KEY,
    firstname VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    CONSTRAINT uk_author UNIQUE (firstname, lastname, type)
);

CREATE TABLE review (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL REFERENCES product(id),
    author_id BIGINT NOT NULL REFERENCES author(id),
    notation INTEGER NOT NULL,
    comment TEXT,
    review_date TIMESTAMP NOT NULL
);
