# 📱 Mobile Store Management API

A robust **Spring Boot REST API** for managing a mobile store. This backend application provides RESTful services to manage mobile products, enabling efficient CRUD operations with a MySQL database. It follows a clean layered architecture using Spring Boot, Spring Data JPA, and Maven.

---

## 🚀 Project Overview

The **Mobile Store Management API** is designed to simplify mobile inventory management by providing RESTful endpoints for adding, updating, retrieving, and deleting mobile products. The application is built with industry-standard practices using Spring Boot and follows a scalable backend architecture.

---

## ✨ Features

- Create a new mobile product
- Retrieve all mobile products
- Get mobile details by ID
- Update existing mobile information
- Delete mobile records
- RESTful API design
- MySQL database integration
- Spring Data JPA Repository
- Exception handling
- Maven project structure

---

## 🛠️ Tech Stack

| Technology | Description |
|------------|-------------|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Web | REST API Development |
| Spring Data JPA | Database Access |
| MySQL | Relational Database |
| Maven | Build Tool |
| Eclipse IDE | Development Environment |
| Postman | API Testing |

---

## 📂 Project Structure

```
mobile-store-management-api
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.yaswanth.mobile
│   │   │       ├── controller
│   │   │       ├── model
│   │   │       ├── repository
│   │   │       └── MobileApplication.java
│   │   │
│   │   └── resources
│   │       ├── application.properties
│   │
│   └── test
│
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

## 📌 REST API Endpoints

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/mobiles` | Retrieve all mobiles |
| GET | `/mobiles/{id}` | Retrieve mobile by ID |
| POST | `/mobiles` | Add a new mobile |
| PUT | `/mobiles/{id}` | Update mobile details |
| DELETE | `/mobiles/{id}` | Delete a mobile |

> **Note:** Replace the endpoint names if your controller uses different mappings.

---

## 🗄️ Database

**Database:** MySQL

Example Table:

| Column | Type |
|---------|------|
| id | INT |
| brand | VARCHAR |
| model | VARCHAR |
| price | DECIMAL |
| storage | VARCHAR |
| color | VARCHAR |

---

## ⚙️ Installation

### Clone Repository

```bash
git clone https://github.com/yourusername/mobile-store-management-api.git
```

### Navigate to Project

```bash
cd mobile-store-management-api
```

### Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/mobiledb
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

Application starts on:

```
http://localhost:8080
```

---

## 🧪 API Testing

Use **Postman** or any REST client to test the endpoints.

Example:

```
GET http://localhost:8080/mobiles
```

---

## 📸 Screenshots

Add screenshots here after testing your APIs.

Example:

```
screenshots/
├── get-all.png
├── create-mobile.png
├── update-mobile.png
└── delete-mobile.png
```

---

## 🔮 Future Enhancements

- Validation using Bean Validation
- Global Exception Handling
- Swagger / OpenAPI Documentation
- Pagination & Sorting
- Search by Brand or Model
- JWT Authentication
- Role-Based Authorization
- Docker Support
- Unit & Integration Testing

---

## 👨‍💻 Author

**Yaswanth Gurindapalli**

- Java Full Stack Developer
- Spring Boot | REST API | MySQL | Java

GitHub:
https://github.com/yourusername

LinkedIn:
https://linkedin.com/in/your-linkedin-profile

---

## 📄 License

This project is intended for educational and portfolio purposes.
