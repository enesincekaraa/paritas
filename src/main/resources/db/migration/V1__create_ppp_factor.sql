create table ppp_factor (
    id bigint generated always as identity primary key ,
    country_code varchar(3) not null ,
    year integer not null ,
    value numeric not null ,

    constraint uk_ppp_factor_country_year unique (country_code,year),
    constraint ck_ppp_factor_country_code check (country_code ~ '^[A-Z]{3}$'),
    constraint ck_ppp_factor_value_positive check (value > 0)
);


