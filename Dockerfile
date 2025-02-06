# Stage 1: Build the application
FROM maven:3.9.9-eclipse-temurin-23 AS builder

WORKDIR /app

# Copy only necessary files to leverage Docker caching
COPY pom.xml ./
RUN mvn dependency:go-offline  # Pre-download dependencies

# Copy the project files
COPY src ./src
COPY .env .env

# Build the application (skipping tests for faster builds)
RUN mvn clean package -DskipTests

# Stage 2: Create the final runtime image
FROM eclipse-temurin:23-jdk

WORKDIR /app

# Copy the built JAR from the builder stage
COPY --from=builder /app/target/*.jar app.jar
COPY --from=builder /app/.env .env

# Expose application port
EXPOSE 8080

# Run the application with explicit .env loading
ENTRYPOINT ["java", "-jar", "app.jar"]
