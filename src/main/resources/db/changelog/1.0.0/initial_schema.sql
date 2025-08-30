--create schema postgis;
--
--create extension postgis with schema postgis;

create schema data;

CREATE TABLE data.students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    uuid VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    surname VARCHAR(255) NOT NULL,
    date_naissance DATETIME,
    taille INT
);