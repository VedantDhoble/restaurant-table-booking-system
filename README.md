# 🍽️ Restaurant Table Booking System
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen.svg)]()
[![Java](https://img.shields.io/badge/Java-17-orange.svg)]()
[![License](https://img.shields.io/badge/License-MIT-blue.svg)]()

## 📋 Overview
Enterprise-level restaurant table booking system built with Spring Boot and React.

## 🚀 Features
- JWT Authentication
- Real-time table availability
- Email notifications
- Admin dashboard
- Booking management

## 🛠️ Tech Stack
**Backend:** Spring Boot, Spring Security, JWT, MySQL, Redis
**Frontend:** React, Redux, Material-UI
**DevOps:** Docker, GitHub Actions, AWS

## 📦 Installation

### Prerequisites
- Java 17
- Maven 3.5+
- MySQL 8.0
- Node.js 16+

## 📁 Project Structure
restaurant-table-booking-system/
├── backend/ # Spring Boot REST API
├── frontend/ # React Application
├── docs/ # Documentation
└── README.md # This file

## 📁 Backend Structure
backend/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── yourcompany/
│   │   │           └── restaurantbooking/
│   │   │               ├── RestaurantBookingApplication.java
│   │   │               ├── controller/
│   │   │               ├── service/
│   │   │               ├── repository/
│   │   │               ├── entity/
│   │   │               ├── dto/
│   │   │               ├── config/
│   │   │               ├── security/
│   │   │               └── exception/
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       └── application-prod.properties
│   └── test/
└── pom.xml 