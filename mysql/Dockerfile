FROM mysql:8.4
COPY cvs/ /var/lib/mysql-files/
COPY script/ /docker-entrypoint-initdb.d/
ENV MYSQL_USER=user
ENV MYSQL_PASSWORD=pass
ENV MYSQL_DATABASE=Zooloski_vrt