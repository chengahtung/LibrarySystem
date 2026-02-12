# Library System

Spring Boot REST API built with **Java 17** and **MSSQL (SQL Server Express)**.

---

## Disclaimer

This project is developed for technical assessment and demonstration purposes.
It is intended for local development only and is not production-ready.

---

## Tech Stack

* Java 17
* Spring Boot
* Maven
* MSSQL (SQLEXPRESS)
* JPA / Hibernate
* Swagger

---

## Setup

### 1. Clone Repository

```bash
git clone https://github.com/chengahtung/LibrarySystem.git
cd LibrarySystem
```

---

### 2. Database Preparation

* Create a local MSSQL database (e.g. `TESTDB`)
* Execute the script located at:

```
/database/schema.sql
```

---

### 3. Configure Database

Update:

```
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=YOUR_DB_NAME;encrypt=true;trustServerCertificate=true
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
```

---

### 4. Run Application

From IntelliJ:

* Import as Maven project
* Ensure Java 17 is configured
* Run the main Spring Boot application class

Default port:

```
http://localhost:8080
```

Swagger:

```
http://localhost:8080/swagger-ui.html
```

---

## Notes
* Designed for local development only
* Requires local MSSQL instance
* SQL schema must be executed before startup

