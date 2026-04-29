# 🛒 ShopApp - Full Stack E-Commerce Application

## 📌 Overview
ShopApp is a full-stack e-commerce web application built using **Spring Boot**, **MySQL**, and **React**.  
It allows users to browse products, manage carts, place orders, and simulate payments.

---

## 🚀 Features

### 👤 User Module
- User Registration & Login
- Session-based authentication
- Logout functionality

### 🛍️ Product Module
- View all products
- Admin can add, update, delete products

### 🛒 Cart Module
- Add items to cart
- Remove items from cart
- View cart

### 📦 Order Module
- Place order
- View orders

### 💳 Payment Module
- Simulated payment system

---

## 🏗️ Tech Stack

### Backend
- Java (Spring Boot)
- Spring Data JPA / Hibernate
- MySQL

### Frontend
- React
- Axios
- React Router

---

## 📁 Project Structure
ShopApp/
├── shopsphere-ui/ # React frontend
├── src/ # Spring Boot backend
├── pom.xml
└── README.md

---

## ⚙️ Setup Instructions

### 🔹 Backend (Spring Boot)

1. Configure MySQL in `application.properties`:
spring.datasource.url=jdbc:mysql://localhost:3306/shopsphere_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

2. Run the application:
mvn spring-boot:run

---

### 🔹 Frontend (React)
cd shopsphere-ui
npm install
npm start

Frontend runs on:
http://localhost:3000


Backend runs on:
http://localhost:8082

---

## 🔗 API Endpoints (Sample)

- GET /products
- POST /register
- POST /login
- POST /cart/items
- POST /orders
- POST /payments/simulate

---

## 📸 Screenshots
_Add screenshots here (Home, Login, Cart, Orders)_

---

## 🎯 Future Improvements
- JWT Authentication
- Payment Gateway Integration
- Responsive UI enhancements
- Deployment (AWS / Render)

---

## 👨‍💻 Author
**Harish Naick**  
GitHub: https://github.com/harishnaick

---
