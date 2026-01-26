#!/bin/bash

# Остановка и удаление всех контейнеров Docker
docker stop $(docker ps -a -q)
docker rm $(docker ps -a -q)
docker volume rm pgdata
docker volume create pgdata
docker run --name spring-map -p 5432:5432 -e POSTGRES_PASSWORD=secret -v pgdata:/var/lib/postgresql/data -v ./postgres/script:/docker-entrypoint-initdb.d -e CREATE_DATABASES=countryDataBase -e TZ=GMT+3 -e PGTZ=GMT+3 -d postgres:15.1 --max_prepared_transactions=100
