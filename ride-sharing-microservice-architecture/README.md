# Ride-Sharing Microservice Architecture

A GitHub-ready starter project that demonstrates a ride-sharing platform built with **Spring Boot microservices**, **Docker**, **Kubernetes**, and cloud-oriented infrastructure patterns aligned with **AWS ECS, RDS, and S3**.

## Services
- **api-gateway**: Single entry point for the platform
- **rider-service**: Manages riders and ride requests
- **driver-service**: Manages drivers and availability
- **trip-service**: Creates and updates trips by coordinating rider + driver state

## Tech Stack
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- PostgreSQL
- Docker / Docker Compose
- Kubernetes manifests
- AWS deployment templates (starter task definitions / service notes)

## Local Run
### 1) Start with Docker Compose
```bash
docker compose up --build
```

Services:
- API Gateway: `http://localhost:8080`
- Rider Service: `http://localhost:8081`
- Driver Service: `http://localhost:8082`
- Trip Service: `http://localhost:8083`

### 2) Sample API Calls
Create rider:
```bash
curl -X POST http://localhost:8080/api/riders \
  -H "Content-Type: application/json" \
  -d '{"name":"Sai Krishna","email":"sai@example.com"}'
```

Create driver:
```bash
curl -X POST http://localhost:8080/api/drivers \
  -H "Content-Type: application/json" \
  -d '{"name":"Alex","carModel":"Toyota Camry","available":true}'
```

Request trip:
```bash
curl -X POST http://localhost:8080/api/trips/request \
  -H "Content-Type: application/json" \
  -d '{"riderId":1,"pickup":"Downtown Charlotte","dropoff":"UNC Charlotte"}'
```

Get all trips:
```bash
curl http://localhost:8080/api/trips
```

## Project Structure
```text
ride-sharing-microservice-architecture/
├── api-gateway/
├── rider-service/
├── driver-service/
├── trip-service/
├── kubernetes/
├── aws/
├── docker-compose.yml
└── .gitignore
```

## Resume Alignment
This repository is structured to support bullets such as:
- Designed and implemented containerized microservices using Spring Boot, Docker, and Kubernetes
- Integrated AWS ECS, Amazon RDS, and S3 for cloud-oriented deployment design
- Enabled service isolation, horizontal scalability, and load-balanced request handling
- Validated service reliability through staged deployments and local integration testing

## Notes
- This is a **starter architecture** intended for portfolio and interview demonstrations.
- S3 integration is represented through configuration scaffolding and documented extension points.
- ECS deployment files are included as deployable templates that you can customize with your AWS account values.
