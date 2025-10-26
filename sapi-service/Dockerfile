# Stage 1: Build stage
FROM maven:3.9.6-eclipse-temurin-17 AS builder

WORKDIR /app

# Copy project files
COPY pom.xml .
COPY src ./src

# Build the Spring Boot jar (tanpa test)
RUN mvn clean package -DskipTests

# Stage 2: Runtime stage (lebih ringan)
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copy hasil build dari stage pertama
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
