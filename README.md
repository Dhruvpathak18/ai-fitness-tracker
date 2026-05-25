<h1 align="center">🚀 AI-Powered Fitness Tracker</h1>


# 📌 Overview

AI-Powered Fitness Tracker is a **distributed full-stack fitness management platform** designed using modern cloud-native microservices principles.

The system provides:

- 🔐 Secure authentication using Keycloak
- 📊 Workout & activity tracking
- 🤖 AI-generated fitness insights using Google Gemini
- ⚡ Event-driven communication using Apache Kafka
- 🧩 Independent scalable services
- 🌐 API Gateway based routing
- ☁️ Centralized configuration management

---

# 🏗️ System Architecture

```text
  [ Client Application ]
            │
            ▼
     +-------------+        +--------------+
     | API Gateway |───────▶|   Keycloak   |
     +-------------+        +--------------+
            │
            ├───────────────────────────────┐
            ▼                               ▼
    +--------------+                +---------------+
    | User Service |                | Activity Svc  |
    | (PostgreSQL) |                |   (MongoDB)   |
    +--------------+                +---------------+
                                            │
                                            ▼
                                    +---------------+
                                    | Apache Kafka  |
                                    +---------------+
                                            │
                                            ▼
    +--------------+                +---------------+
    |Google Gemini |◀───────────────|  AI Service   |
    |      API     |                |   (MongoDB)   |
    +--------------+                +---------------+
```

---

# ⚙️ Core Infrastructure

The entire ecosystem relies on centralized cloud-native infrastructure components:

| Component | Purpose |
|----------|----------|
| Spring Cloud Config | Centralized external configuration |
| Netflix Eureka | Dynamic service discovery |
| API Gateway | Request routing & filtering |
| Apache Kafka | Event streaming platform |
| Keycloak | Identity & access management |

---

# ✨ Key Features

## 🔐 Authentication & Security
- OAuth2 / OIDC authentication
- JWT token-based authorization
- Role-based access management
- Secure API Gateway routing

## 📈 Activity Tracking
- Workout logging
- Activity history management
- User profile & metrics handling

## 🤖 AI-Powered Insights
- Smart workout recommendations
- AI-generated summaries
- Gemini-powered fitness analysis

## ⚡ Event-Driven Communication
- Kafka-based asynchronous messaging
- Decoupled microservice interactions
- Real-time event publishing & consumption


---

# 🛠️ Technology Stack

| Domain | Technologies |
|------|--------------|
| Frontend | React.js, Node.js |
| Backend |  Spring Boot  |
| Gateway | Spring Cloud Gateway |
| Service Discovery | Netflix Eureka |
| Configuration | Spring Cloud Config |
| Messaging | Apache Kafka |
| Relational DB | PostgreSQL |
| NoSQL DB | MongoDB |
| Security | Keycloak |
| AI Integration | Google Gemini API |
| Containerization | Docker |

---

# 🎛️ Microservices Port Registry

| Service | Port | Description |
|--------|------|-------------|
| config-server | 8888 | Centralized configuration management |
| eureka-server | 8761 | Service registry & discovery |
| keycloak | 8080 | Authentication & JWT issuance |
| api-gateway | 8084 | Single entry point for all APIs |
| kafka-broker | 9092 | Kafka message broker |
| user-service | 8081 | User profile management |
| activity-service | 8082 | Workout/activity management |
| ai-service | 8083 | AI recommendations & insights |
