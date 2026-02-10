#!/bin/bash

docker run --name postgres --rm -p 5432:5432 \
-e POSTGRES_USER=user \
-e POSTGRES_PASSWORD=password \
-e POSTGRES_DB=db \
postgres
