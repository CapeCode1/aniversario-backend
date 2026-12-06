
# ETAPA 1: Construcción con Maven
FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests

# ETAPA 2: Ejecución
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/aniversario-0.0.1-SNAPSHOT.jar app.jar

# Puerto de Render
EXPOSE 8080

# Arrancar Spring Boot
ENTRYPOINT ["sh", "-c", "java -Dserver.port=${PORT:-8080} -jar app.jar"]
