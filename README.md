# Employee-Department Microservices Project

A Spring Boot Microservices application built using Java 17, Spring Boot, PostgreSQL, Redis, RabbitMQ, Apache Kafka, Docker, Nginx, and Spring Cloud API Gateway.

This project demonstrates microservice communication, REST APIs, caching, asynchronous messaging, load balancing, and containerization.

## 🚀 Technologies Used

- Java 17
- Spring Boot 3.4.5
- Spring Cloud Gateway
- Spring Data JPA
- PostgreSQL
- Redis
- RabbitMQ
- Apache Kafka
- Docker & Docker Compose
- Nginx
- Maven
- REST API
- DTO Pattern

## 📁 Project Structure

```text
employee-department-microservices/
│
├── employee-service/
│   └── src/
│
├── department-service/
│   └── src/
│
├── api-gateway/
│   └── src/
│
├── nginx/
│   └── nginx.conf
│
├── docker/
│   ├── employee.Dockerfile
│   ├── department.Dockerfile
│   ├── gateway.Dockerfile
│   └── init/
│       └── 01-create-databases.sql
│
└── docker-compose.yml
```

## 🏗️ Microservices Architecture

### 1. Employee Service
- Manages employee information.
- Creates and retrieves employees.
- Communicates with Department Service using REST Client.
- Uses Redis for caching employee data.
- Publishes employee-created events to RabbitMQ and Kafka.

Port: `8081`

### 2. Department Service
- Manages department information.
- Creates and retrieves departments.
- Provides department details to Employee Service.
- Consumes employee-created events from RabbitMQ and Kafka.

Port: `8082`

### 3. API Gateway
- Acts as a single entry point for client requests.
- Routes requests to Employee and Department Services.

Port: `8080`

### 4. Nginx Load Balancer
- Distributes Employee Service requests between two Employee Service containers.
- Demonstrates load balancing.

Port: `8085`

## 🔌 API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/departments` | Create Department |
| GET | `/api/departments` | Get All Departments |
| POST | `/api/employees` | Create Employee |
| GET | `/api/employees` | Get All Employees |

## 📦 Infrastructure Services

| Technology | Purpose | Port |
|---|---|---|
| PostgreSQL | Persistent database | 5432 |
| Redis | Employee caching | 6379 |
| RabbitMQ | Message broker | 5672 |
| RabbitMQ Management | Web dashboard | 15672 |
| Kafka | Event streaming | 9092 |
| Nginx | Load balancing | 8085 |
| API Gateway | API routing | 8080 |

## ⚡ Key Features

### 1. Microservices Architecture
Employee and Department are independently developed Spring Boot applications.

### 2. DTO Pattern
Uses Data Transfer Objects to transfer data between application layers and services.

### 3. Inter-Service Communication
Employee Service communicates with Department Service using REST Client.

### 4. Redis Caching
- Caches employee GET API responses.
- Reduces repeated database calls.
- Evicts employee cache when a new employee is created.

### 5. RabbitMQ Messaging
- Employee Service publishes employee-created messages.
- Department Service consumes messages asynchronously.

### 6. Apache Kafka
- Employee Service publishes employee-created JSON events.
- Department Service consumes Kafka events.
- Uses Kafka topics, partitions, and consumer groups.

### 7. Nginx Load Balancing
Distributes incoming Employee Service requests between two service instances.

### 8. Docker Compose
Runs microservices and infrastructure components using containers.

## ▶️ How to Run the Project

### Prerequisites

Install the following:

- Java 17
- Docker Desktop
- Git
- Postman

### Step 1: Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### Step 2: Navigate to Project Folder

```bash
cd employee-department-microservices
```

### Step 3: Start All Services

```bash
docker compose up -d --build
```

### Step 4: Check Running Containers

```bash
docker compose ps
```

### Step 5: View Application Logs

```bash
docker compose logs -f employee-service-1
```

```bash
docker compose logs -f department-service
```

## 🧪 Testing with Postman

### Create Department

POST:

```text
http://localhost:8080/api/departments
```

Example JSON:

```json
{
  "name": "IT",
  "description": "Information Technology"
}
```

### Create Employee

POST:

```text
http://localhost:8080/api/employees
```

Example JSON:

```json
{
  "name": "Arun",
  "email": "arun@example.com",
  "departmentId": 1
}
```

### Get All Employees

GET:

```text
http://localhost:8080/api/employees
```

### Get All Departments

GET:

```text
http://localhost:8080/api/departments
```

## 🔍 Monitoring and Verification

### Redis

```bash
docker compose exec redis redis-cli ping
```

Expected output:

```text
PONG
```

### RabbitMQ Management Dashboard

Open:

```text
http://localhost:15672
```

Default local development credentials:

```text
Username: guest
Password: guest
```

### Kafka Topic

List Kafka topics:

```bash
docker compose exec kafka /opt/kafka/bin/kafka-topics.sh --list --bootstrap-server localhost:9092
```

Consume employee events:

```bash
docker compose exec kafka /opt/kafka/bin/kafka-console-consumer.sh --topic employee-created --from-beginning --bootstrap-server localhost:9092
```

## 🎯 Learning Outcomes

Through this project, I learned and implemented:

- Building REST APIs using Spring Boot.
- Microservices architecture.
- Inter-service REST communication.
- DTO-based data transfer.
- PostgreSQL integration.
- Redis caching.
- RabbitMQ producer and consumer.
- Apache Kafka producer and consumer.
- JSON event serialization and deserialization.
- API Gateway routing.
- Nginx load balancing.
- Docker multi-stage builds.
- Docker Compose container orchestration.

## 👨‍💻 Author

Developed as a hands-on learning project to understand Spring Boot Microservices and distributed systems concepts.

