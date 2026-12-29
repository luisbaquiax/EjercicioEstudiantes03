# Etapa 1: compilar la aplicación
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY .mvn .mvn
COPY mvnw .

RUN chmod +x mvnw

COPY src ./src

RUN ./mvnw -B -DskipTests clean package

# Etapa 2: ejecutar únicamente la aplicación, con JRE y sin privilegios de root
FROM bellsoft/liberica-openjre-alpine:21

RUN addgroup -S -g 10001 app \
    && adduser -S -D -H -u 10001 -G app app

WORKDIR /app

# El JAR pertenece a root: el usuario de la aplicación puede leerlo, pero no modificarlo.
COPY --from=build /app/target/*.jar /app/app.jar

USER 10001:10001

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "/app/app.jar"]
