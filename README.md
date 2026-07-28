# Midas
Project repo for the JPMC Advanced Software Engineering Forage program

---

# JPMorgan Chase & Co. – Midas Core Virtual Internship Project
## Overview
This project was completed as part of the JPMorgan Chase Software Engineering Virtual Experience Program. The objective of the simulation was to build and extend Midas Core, a backend financial transaction processing service using Spring Boot, Kafka, and H2 Database.
The system processes incoming financial transactions, validates them, applies incentives through an external API, updates user balances, and exposes a REST API to query balances.

---

# Structure
```
src/main/java
│
├── controller
│     └── BalanceController.java
│
├── service
│     └── TransactionService.java
│
├── repository
│     └── UserRepository.java
│
├── kafka
│     └── TransactionListener.java
│
├── model
│     ├── Transaction.java
│     ├── User.java
│     └── Balance.java
│
└── MidasCoreApplication.java
```
---

# Tech Stack
* Java
* Spring Boot
* apache Kafka
* H2 In-Memory Database
* REST APIs
* Maven
* JUnit Testing
---
