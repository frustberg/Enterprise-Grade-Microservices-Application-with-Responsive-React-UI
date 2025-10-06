# Enterprise-Grade-Microservices-Application-with-Responsive-React-UI
Enterprise-grade microservices application with Spring Boot, Spring Cloud, and React. Features include independent services (User, Auth, Order, Notification), API Gateway, service discovery, JWT security, HTTPS, Dockerized deployment, and responsive React frontend. Production-ready with monitoring and token revocation support.

---

## Project Overview

This application demonstrates a fully functional microservices architecture with modern industry standards. It includes:

* **Independent Services**: User, Authentication, Order, and Notification services.
* **API Gateway**: Centralized routing and authentication via Spring Cloud Gateway.
* **Service Discovery**: Dynamic service registration and discovery using Spring Cloud Netflix Eureka.
* **Load Balancing**: Implemented via Ribbon for efficient inter-service communication.
* **Security**: JWT-based authentication, HTTPS, token revocation/blacklist support.
* **Database**: MongoDB and MySQL support for persistent storage.
* **Frontend**: React application with responsive UI and API integration.
* **Containerization**: Dockerized services with `docker-compose` orchestration.
* **Monitoring & Management**: Actuator endpoints with access control.

---

## Features

### Authentication & Authorization

* JWT token-based authentication.
* Role-based access control (Admin, User, etc.).
* Immediate token revocation through blacklist.

### User Service

* Manage users: registration, profile management.
* Secure user data with encrypted passwords.

### Order Service

* Create, view, update, and delete orders.
* Real-time order status updates.

### Notification Service

* Email notifications for user actions and order updates.
* Extensible for SMS or push notifications.

### API Gateway

* Centralized entry point for all services.
* Handles authentication, routing, and rate limiting.

### Service Discovery & Load Balancing

* Automatic registration of services in Eureka server.
* Client-side load balancing using Ribbon for high availability.

### Frontend (React)

* User-friendly dashboard.
* Secure authentication flow.
* Integration with all backend services.

---

## Technology Stack

| Layer            | Technology                             |
| ---------------- | -------------------------------------- |
| Backend Services | Spring Boot, Spring Cloud, Java        |
| Frontend         | React, Axios, Tailwind CSS             |
| Database         | MySQL, MongoDB                         |
| Security         | Spring Security, JWT, HTTPS            |
| Containerization | Docker, Docker Compose                 |
| Monitoring       | Spring Actuator, Prometheus (optional) |
| Build Tools      | Maven, Gradle (optional)               |

---

## Getting Started

### Prerequisites

* Docker & Docker Compose installed
* Java 17+
* Node.js & npm (for frontend)
* Git

### Clone the Repository

```bash
git clone https://github.com/frustberg/Enterprise-Grade-Microservices-Application-with-Responsive-UI.git
cd Enterprise-Grade-Microservices-Application-with-Responsive-UI
```

### Running via Docker Compose

```bash
docker-compose up --build
```

* This will spin up all services (User, Auth, Order, Notification) and MongoDB/MySQL databases.
* Access **React frontend** at `http://localhost:3000`.
* Eureka dashboard at `http://localhost:8761`.

### Running Services Individually

#### Backend

```bash
cd <service-name>
./mvnw spring-boot:run
```

#### Frontend

```bash
cd frontend
npm install
npm start
```

---

### Security Configuration

* HTTPS enabled in `application.yml`.
* JWT tokens issued by Authentication service.
* Token blacklist to revoke tokens immediately.
* Actuator endpoints protected via roles.

---

### Project Structure

```
enterprise-microservices/
├── auth-service/
├── user-service/
├── order-service/
├── notification-service/
├── api-gateway/
├── frontend/
├── docker-compose.yml
└── README.md
```

---

### Environment Variables

* Defined per service in `.env` files.
* Example for Auth Service:

```env
JWT_SECRET=your_secret_key
JWT_EXPIRATION=3600
DB_URL=jdbc:mysql://localhost:3306/auth
DB_USERNAME=root
DB_PASSWORD=pass
```

---

### Monitoring & Metrics

* Actuator endpoints at `/actuator` (secured)
* Optional integration with Prometheus/Grafana

---

### Contributing

1. Fork the repository
2. Create your branch (`git checkout -b feature-xyz`)
3. Commit your changes (`git commit -m 'Add feature'`)
4. Push to branch (`git push origin feature-xyz`)
5. Create a Pull Request

---

### Contact

* Abhishek Mahajan
* Email: [abhishekmahajan235@gmail.com](mailto:abhishekmahajan235@gmail.com)
* GitHub: [github.com/frustberg](https://github.com/frustberg)

````

