docker build -t zooloski-mysql-image .

docker rm -f zooloski-mysql-container || true
docker run -d --name zooloski-mysql-container -p 3306:3306 -e MYSQL_ROOT_PASSWORD=rootpassword zooloski-mysql-image