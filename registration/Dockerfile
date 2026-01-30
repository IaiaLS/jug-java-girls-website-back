
FROM maven:3.9.9 AS build
WORKDIR /app

COPY pom.xml /app
RUN mvn dependency:go-offline

COPY src /app/src
RUN mvn clean install -DskipTests

FROM amazoncorretto:21-alpine3.20

WORKDIR /app

COPY --from=build  /app/target/*.jar /app/app.jar
COPY src/main/resources/db/migration /flyway/sql

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
