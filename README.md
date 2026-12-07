# Car Rental Management System

A web-based car rental management application built with Java and Spring Boot as part of the HSF302 coursework.

## Overview

The application supports two roles: **Admin** and **Customer**.

### Admin
- Manage cars and car producers.
- Manage customer records.
- Create, update, and manage car rental records.
- View rental reports within a selected date range.
- Manage rental reviews.

### Customer
- Register and sign in.
- Browse available cars and view car details.
- Manage a customer profile.
- Create car rental requests and view rental history.

## Tech Stack

- **Language:** Java 21
- **Backend:** Spring Boot 4.1.2, Spring MVC, Spring Data JPA, Spring Security, Bean Validation
- **Frontend:** Thymeleaf, HTML, CSS
- **Database:** Microsoft SQL Server
- **Build Tool:** Maven

## Project Structure

```text
src/main/java/car/carenting/
├── account/       # Authentication and registration
├── car/           # Car management
├── carproducer/   # Car producer management
├── carrental/     # Rental management and reports
├── config/        # Security and application configuration
├── customer/      # Customer management and customer portal
└── review/        # Rental review management

src/main/resources/
├── static/        # CSS and static assets
└── templates/     # Thymeleaf views
```

## Getting Started

### Prerequisites

- JDK 21
- Microsoft SQL Server (the project is configured for a local SQL Server instance)

### Create the database

1. Open SQL Server Management Studio (SSMS) and connect to your SQL Server instance.
2. Open `FUCarRentingSystem_DB.sql` from the project root.
3. Execute the script. It creates the `FUCarRentingSystemDB` database, the required tables, foreign keys, and check constraints.

> The SQL file contains the database schema; it does not contain `INSERT` statements for sample records.

### Configure the database

The application reads database connection settings from environment variables so credentials are not stored in the source code.

Set the following variables in your terminal:

**Windows PowerShell**

```powershell
$env:DB_URL="jdbc:sqlserver://localhost:1433;databaseName=FUCarRentingSystemDB;encrypt=false"
$env:DB_USERNAME="your_sql_server_username"
$env:DB_PASSWORD="your_sql_server_password"
```

**macOS / Linux**

```bash
export DB_URL="jdbc:sqlserver://localhost:1433;databaseName=FUCarRentingSystemDB;encrypt=false"
export DB_USERNAME="your_sql_server_username"
export DB_PASSWORD="your_sql_server_password"
```

### Run the application

**Windows**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS / Linux**

```bash
./mvnw spring-boot:run
```

Open `http://localhost:8080` in your browser.

## Notes

- Hibernate schema generation is disabled (`hbm2ddl.auto=none`); the required database tables must already exist.
- Configure your own SQL Server credentials through environment variables. Do not commit real passwords or local environment files.
