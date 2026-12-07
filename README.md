# Car Rental Management System

A web-based car rental management application developed with **Java 21, Spring Boot, Thymeleaf, and Microsoft SQL Server** as part of the HSF302 coursework.

## Overview

The system provides separate workflows for administrators and customers.

### Admin
- Manage cars and car producers.
- Manage customer records.
- Manage car rental records.
- View rental reports within a selected date range.
- Manage rental reviews.

### Customer
- Register and sign in.
- Browse available cars and view car details.
- View and update a customer profile.
- Submit car rental requests.
- View rental history.

## Tech Stack

| Area | Technologies |
|---|---|
| Language | Java 21 |
| Backend | Spring Boot 4.1.2, Spring MVC, Spring Data JPA, Spring Security |
| Frontend | Thymeleaf, HTML, CSS |
| Database | Microsoft SQL Server |
| Validation | Jakarta Bean Validation |
| Build Tool | Maven |
| Other | Lombok, Thymeleaf Layout Dialect |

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
- Microsoft SQL Server
- SQL Server Management Studio (SSMS)
- Git (optional)

### 1. Clone the repository

```bash
git clone https://github.com/viethq181105/Car-Rental-Management-System.git
cd Car-Rental-Management-System
```

### 2. Create the database

1. Open SQL Server Management Studio and connect to your SQL Server instance.
2. Open `FUCarRentingSystem_DB.sql` from the project root.
3. Execute the script.

The script creates the `FUCarRentingSystemDB` database, six tables, foreign keys, and check constraints.

> The SQL script creates the database schema only. It does not insert sample cars, producers, or customers.

### 3. Configure the database connection

Set the following environment variables in the same terminal session used to run the application.

**Windows PowerShell**

```powershell
$env:DB_URL="jdbc:sqlserver://localhost:1433;databaseName=FUCarRentingSystemDB;encrypt=false"
$env:DB_USERNAME="your_sql_server_username"
$env:DB_PASSWORD="your_sql_server_password"
```

**Windows CMD**

```cmd
set DB_URL=jdbc:sqlserver://localhost:1433;databaseName=FUCarRentingSystemDB;encrypt=false
set DB_USERNAME=your_sql_server_username
set DB_PASSWORD=your_sql_server_password
```

**macOS / Linux**

```bash
export DB_URL="jdbc:sqlserver://localhost:1433;databaseName=FUCarRentingSystemDB;encrypt=false"
export DB_USERNAME="your_sql_server_username"
export DB_PASSWORD="your_sql_server_password"
```

Replace the username and password with your own SQL Server credentials.

### 4. Run the application

**Windows**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS / Linux**

```bash
./mvnw spring-boot:run
```

Open http://localhost:8080 in your browser.

## Demo Admin Account

On application startup, `DemoDataConfig` checks whether the following account exists. If it does not, the application creates it and encodes the password using the configured `PasswordEncoder`.

| Field | Demo value |
|---|---|
| Email | `admin@fucar.com` |
| Password | `Admin@123` |
| Role | `ADMIN` |

> **Demo only:** These credentials are visible in the source code and are intended only for local coursework demonstration. Do not reuse this password or hard-coded account configuration in production.

Customers can create an account through the registration page.

## Important Notes

- Hibernate schema generation is disabled (`hbm2ddl.auto=none`). Run the SQL script before starting the application.
- The SQL script does not include sample car, producer, or customer records.
- SQL Server credentials are supplied through environment variables. Do not commit real credentials or local environment files.
