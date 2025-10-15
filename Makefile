# Makefile for the Spring Boot Bulletin Board

# Variables
JAR_FILE = build/libs/bulletin-board-0.0.1-SNAPSHOT.jar

.PHONY: all build run clean test help

all: help

# Build the application
build:
	@echo "Building the application..."
	@./gradlew build

# Run the application in the background
run: build
	@echo "Running the application in the background..."
	@nohup java -jar $(JAR_FILE) > app.log 2>&1 &
	@echo "Application started. Log output is in app.log"

# Stop the application
stop:
	@echo "Stopping the application..."
	@pkill -f "java -jar $(JAR_FILE)"
	@echo "Application stopped."

# Clean the project
clean:
	@echo "Cleaning the project..."
	@./gradlew clean

# Run the k6 performance test
test:
	@echo "Running performance test..."
	@k6 run performance-test.js

# Display help
help:
	@echo "Available commands:"
	@echo "  make build - Builds the Spring Boot application"
	@echo "  make run   - Builds and runs the application in the background"
	@echo "  make stop  - Stops the background application"
	@echo "  make clean - Cleans the project"
	@echo "  make test  - Runs the k6 performance test"
