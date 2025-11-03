create table client_profile(
    id BIGSERIAL PRIMARY KEY,
    name varchar NOT NULL,
    surname varchar NOT NULL,
    cpf varchar(11) NOT NULL,
    picture_url varchar NOT NULL,
    date_of_birth DATE NOT NULL
);