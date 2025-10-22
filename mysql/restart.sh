docker build -t zooloski-mysql-image .

docker stop zooloski-mysql-container
docker rm -f zooloski-mysql-container
docker run -d --name zooloski-mysql-container -p 3306:3306 -e MYSQL_ROOT_PASSWORD=rootpassword zooloski-mysql-image
docker logs -f zooloski-mysql-container