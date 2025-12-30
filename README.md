# 🎬 Movie Reservation Backend System

A production-style **microservices-based backend system** for a movie reservation platform, designed with **scalability, concurrency, and fault tolerance** in mind.

This project focuses on **backend architecture and correctness**, not UI.

---

## 🚀 High-Level Overview

The system allows users to:
- Sign up and authenticate
- Browse movies and showtimes
- Reserve seats safely under high concurrency
- Complete payments
- Receive notifications
- Generate booking and revenue reports

The backend is built using **independent microservices** that communicate via **REST APIs and Kafka events**.

---

## 🧱 Architecture

**Key architectural principles:**
- Each microservice is **independently buildable and deployable**
- Each core service owns **its own database**
- No shared code or shared schemas
- Asynchronous communication using Kafka
- Redis used for concurrency-safe seat locking

### Core Components
- **API Gateway** – Single entry point, JWT validation, routing
- **Auth Service** – User management and authentication
- **Movie Service** – Movies, showtimes, seat layouts
- **Reservation Service** – Seat locking, booking lifecycle
- **Payment Service** – Payment initiation and confirmation
- **Notification Service** – Email/SMS notifications
- **Reporting Service** – Analytics and reporting
- **Kafka** – Event backbone
- **Redis** – Seat locking
- **PostgreSQL** – Per-service persistence

---

## 🗂 Repository Structure