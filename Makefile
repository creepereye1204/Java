# Makefile for the Spring Boot Bulletin Board

# Variables
JAR_FILE = build/libs/bulletin-board-0.0.1-SNAPSHOT.jar

.PHONY: all build run clean test help infra-up infra-down test-visual

all: help

# Build the application
build:
	@echo "Building the application..."
	@./gradlew build

# Run the application in the background, accessible from Docker containers
run: build
	@echo "Running the application in the background..."
	@nohup java -jar -Dserver.address=0.0.0.0 $(JAR_FILE) > app.log 2>&1 &
	@echo "Application started on 0.0.0.0. Log output is in app.log"

# Stop the application
stop:
	@echo "Stopping the application..."
	@pkill -f "java -jar $(JAR_FILE)"
	@echo "Application stopped."

# Clean the project
clean:
	@echo "Cleaning the project..."
	@./gradlew clean

# Run the simple k6 performance test
test:
	@echo "Running simple performance test..."
	@k6 run performance-test.js

# --- Visualization Workflow ---

# Start InfluxDB and Grafana containers
infra-up:
	@echo "Starting InfluxDB and Grafana..."
	@docker-compose up -d influxdb grafana

# Stop and remove InfluxDB and Grafana containers
infra-down:
	@echo "Stopping InfluxDB and Grafana..."
	@docker-compose down

# Run the k6 test and send results to InfluxDB
test-visual:
	@echo "Running k6 test and sending results to InfluxDB..."
	@docker-compose run --rm k6

# Display help
help:
	@echo "Available commands:"
	@echo "  make build      - Builds the Spring Boot application"
	@echo "  make run        - Builds and runs the application on 0.0.0.0"
	@echo "  make stop       - Stops the background application"
	@echo "  make clean      - Cleans the project"
	@echo "  make test       - Runs a simple k6 performance test"
	@echo ""
	@echo "Visualization Workflow:"
	@echo "  make infra-up   - Start InfluxDB and Grafana for visualization"
	@echo "  make test-visual- Run k6 test and send data to the database"
	@echo "  make infra-down - Stop the visualization infrastructure"

