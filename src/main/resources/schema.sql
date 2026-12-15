DROP TABLE IF EXISTS book;
CREATE TABLE book (
    id          BIGSERIAL PRIMARY KEY NOT NULL,
    author      VARCHAR(256) NOT NULL,
    isbn        VARCHAR(256) UNIQUE NOT NULL,
    price       float8 NOT NULL,
    title       VARCHAR(256) NOT NULL,
    version     integer NOT NULL
);