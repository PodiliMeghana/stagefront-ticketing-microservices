# PS006: High-Throughput Event Ticketing & Capacity Management System (StageFront Events)

## Project Overview
StageFront Events is a microservices-based ticketing system designed to handle flash-sale traffic for concerts and sports venues while preventing ticket overbooking using real-time seat counts and hold-state expirations.

## Planned Microservices
- **Event Service:** Create/update events, view event list and seat capacity
- **Booking Service:** Book/cancel tickets, check available seats and hold-state expirations
- **User Service:** User registration, login, and JWT authentication
- **API Gateway:** Single entry point and request routing
- **Eureka Server:** Service registration and discovery

## Tech Stack
- Java, Spring Boot, REST APIs
- Spring Cloud Gateway & Eureka
- MySQL & Spring Data JPA
- Spring Security & JWT
