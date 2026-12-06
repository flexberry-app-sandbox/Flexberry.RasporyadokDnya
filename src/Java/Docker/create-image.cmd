docker build --no-cache -f SQL\Dockerfile.PostgreSql -t rasporyadokdnya-java/postgre-sql ../../SQL

docker build --no-cache -f Dockerfile -t rasporyadokdnya-java/app ../../..
