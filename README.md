
---

# Log Analytics Engine 🚀

### *High-Throughput Asynchronous Log Processing System*

A production-grade backend service built with **Spring Boot**, **Apache Kafka**, and **PostgreSQL** to ingest, process, and archive system logs in real-time. This project is designed to showcase decoupled microservice architecture and fault-tolerant data pipelines.

---

## 🏗️ System Architecture

The system follows an asynchronous event-driven pattern:

1. **Producer API:** A REST entry point that accepts log data and immediately dispatches it to Kafka.
2. **Message Broker (Kafka):** Operates in KRaft mode to act as a distributed persistent buffer, ensuring zero data loss during traffic spikes.
3. **Consumer Service:** An asynchronous worker that listens for new messages, performs processing, and persists data to the archive.
4. **Database (PostgreSQL):** Relational storage used for long-term log archival and structured querying.

---

## 🛠️ Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 3.x (Spring Kafka, Spring Data JPA)
* **Build Tool:** Gradle
* **Messaging:** Apache Kafka (Latest KRaft Mode)
* **Database:** PostgreSQL 16
* **DevOps:** Docker & Docker Compose
* **Utilities:** Lombok, DBeaver

---

## 🚀 Getting Started

### 1. Prerequisites

* **Docker Desktop** installed and running.
* **JDK 21** installed locally.

### 2. Spin up Infrastructure

Run the following command in the root directory to start the Database and Kafka Broker:

```bash
docker-compose up -d

```

### 3. Run the Application

Use the Gradle wrapper to start the service:

```bash
./gradlew bootRun

```

---

## 🔍 API Documentation

| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/logs/send` | Send a raw string log message to the Kafka topic |

---

## 📈 Key Reliability Features

* **Fault Tolerance:** If PostgreSQL goes offline, Kafka retains all log data. The Consumer automatically resumes processing once the database is back online.
* **Non-Blocking I/O:** The Producer API returns a response immediately after sending to Kafka, ensuring low latency for the caller.
* **Scalability:** The architecture allows for multiple Consumer instances to be added to handle increased log volume via Kafka consumer groups.

---

