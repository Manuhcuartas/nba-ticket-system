# 1. ETAPA DE CONSTRUCCIÓN (Maven + JDK)
FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app
COPY pom.xml .
# Descargamos dependencias primero (Caché de capas)
RUN mvn dependency:go-offline
COPY src ./src
# Compilamos el JAR (Saltamos tests aquí porque ya pasaron en el CI)
RUN mvn clean package -DskipTests

# 2. ETAPA DE EJECUCIÓN (Solo JRE ligero)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]