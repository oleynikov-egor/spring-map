\c countryDataBase;
create schema if not exists spring_map;
SET search_path TO spring_map;
create extension if not exists "uuid-ossp";
create table if not exists "country"
(
    id uuid unique not null default uuid_generate_v4() primary key,
    name VARCHAR(50) UNIQUE NOT NULL,
    code varchar(3) unique not null,
    coordinates text not null
);

insert into "country" (name, code, coordinates) values (
  'Bahamas',
  'BS',
  '[[[[-78.98, 26.79], [-78.51, 26.87], [-77.85, 26.84], [-77.82, 26.58], [-78.91, 26.42], [-78.98, 26.79]]], [[[-77.79, 27.04], [-77, 26.59], [-77.173, 25.879], [-77.356, 26.007], [-77.34, 26.53], [-77.788, 26.925], [-77.79, 27.04]]], [[[-78.191, 25.21], [-77.89, 25.17], [-77.54, 24.34], [-77.535, 23.76], [-77.78, 23.71], [-78.034, 24.286], [-78.408, 24.576], [-78.191, 25.21]]]]'
)
ON CONFLICT (code) DO NOTHING;

insert into "country" (name, code, coordinates) values (
  'Falkland Islands',
  'FK',
  '[[[[-61.2, -51.85], [-60, -51.25], [-59.15, -51.5], [-58.55, -51.1], [-57.75, -51.55], [-58.05, -51.9], [-59.4, -52.2], [-59.85, -51.85], [-60.7, -52.3], [-61.2, -51.85]]]]'
)
ON CONFLICT (code) DO NOTHING;