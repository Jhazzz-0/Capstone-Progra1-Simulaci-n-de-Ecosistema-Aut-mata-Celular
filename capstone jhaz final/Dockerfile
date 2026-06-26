# Stage 1: Build the Java application
FROM eclipse-temurin:17-alpine AS builder

WORKDIR /app

# Copy the source code
COPY src/ ./src/

# Compile the Java application, outputting class files to the bin directory
RUN mkdir bin && javac -d bin src/*.java

# Stage 2: Create the runtime image
FROM eclipse-temurin:17-alpine

WORKDIR /app

# Copy the compiled class files from the builder stage
COPY --from=builder /app/bin ./bin

# Set the entrypoint to run the Capstone class
ENTRYPOINT ["java", "-cp", "bin", "Capstone"]
