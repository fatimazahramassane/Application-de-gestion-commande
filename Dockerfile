# === Multi-stage build ===
# Stage 1: Build with Maven
FROM maven:3.9-eclipse-temurin-17 AS builder
WORKDIR /app
COPY pom.xml .
COPY common/pom.xml common/pom.xml
COPY customer-service/pom.xml customer-service/pom.xml
COPY inventory-service/pom.xml inventory-service/pom.xml
COPY order-service/pom.xml order-service/pom.xml
COPY api-gateway/pom.xml api-gateway/pom.xml
COPY discovery-service/pom.xml discovery-service/pom.xml
COPY config-service/pom.xml config-service/pom.xml
COPY analytics-service/pom.xml analytics-service/pom.xml
RUN mvn dependency:go-offline -B

COPY common/src common/src
COPY customer-service/src customer-service/src
COPY inventory-service/src inventory-service/src
COPY order-service/src order-service/src
COPY api-gateway/src api-gateway/src
COPY discovery-service/src discovery-service/src
COPY config-service/src config-service/src
COPY analytics-service/src analytics-service/src
RUN mvn clean package -DskipTests -B

# Stage 2: Runtime
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
ARG SERVICE
COPY --from=builder /app/${SERVICE}/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]