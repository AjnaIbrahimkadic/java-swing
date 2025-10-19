FROM mysql:8.4
COPY script/ /docker-entrypoint-initdb.d/
ENV MYSQL_USER=user
ENV MYSQL_PASSWORD=pass
ENV MYSQL_ROOT_PASSWORD=pass
ENV MYSQL_DATABASE=zoodb