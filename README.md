# RCS Onboarding System

This project is a SpringBoot based microservice designed for **RCS Onboarding**. It features a dynamic form engine that validates submissions against versioned JSON Schemas stored in a database.

---

## How to Run the Project

### 1. Prerequisites
* Java 17
* Maven 3.6+

### 2. Configuration
The application uses an in-memory **H2 Database** by default. To enable the H2 console and validation logging, ensure your `src/main/resources/application.properties` includes the following:

```properties
spring.h2.console.enabled=true
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
```

### 3.Run
Build the project

```mvn clean install```

Run the application

```mvn spring-boot:run```


### 4. Accessing the System

Swagger API Documentation:
http://localhost:8080/swagger-ui/index.html

H2 Database Console:
http://localhost:8080/h2-console

```
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (leave blank)
```

### Core Components

#### Form Template Service
Manages the lifecycle of onboarding forms. It supports **versioning**, ensuring that only one version of a specific `FormType` is **Active** at any given time. When a new active version is created, existing active versions are automatically retired to maintain data integrity.

#### Submissions Module

Handles the lifecycle of a customer form submission. It acts as the orchestrator between the Template Service and the Validation Service. It manages the state transitions of a submission (e.g., SUBMITTED, APPROVED, REJECTED) and triggers events when a form reaches its final state.

#### Schema Validation Service
A decoupled service that utilizes the `networknt/json-schema-validator` library. It validates it against the active **JSON Schema** definition.


### API Documentation

Base URL: http://localhost:8080/api/v1
#### 1. Upload Form Template

POST /forms/templates

Request Body
JSON
```
{
    "formType": "QUALIFICATION",
    "schema": {
        "type": "object",
        "required": ["companyName", "ein"],
        "properties": {
            "companyName": { "type": "string" },
            "ein": { "type": "string" }
        }
    }
}
```

cURL
Bash
```
curl -X POST http://localhost:8080/api/v1/forms/templates \
-H "Content-Type: application/json" \
-d '{
"formType": "QUALIFICATION",
"schema": {
"type": "object",
"required": ["companyName"],
"properties": {
"companyName": { "type": "string" }
}
}
}'
```

#### 2. Get Latest Active Form

GET /forms/latest?type=QUALIFICATION

Example
Bash

```curl "http://localhost:8080/api/v1/forms/latest?type=QUALIFICATION"```

#### 3. Submit Onboarding Data

POST /submissions

Request Body
JSON
```
{
    "formType": "QUALIFICATION",
    "customerName": "ABC Corp",
    "customerEmail": "abc@test.com",
    "formData": {
        "companyName": "ABC Corp",
        "ein": "12-3456789"
    }
}
```

cURL
Bash
````
curl -X POST http://localhost:8080/api/v1/submissions \
-H "Content-Type: application/json" \
-d '{
"formType": "QUALIFICATION",
"customerName": "ABC Corp",
"customerEmail": "abc@test.com",
"formData": {
"companyName": "ABC Corp",
"ein": "12-3456789"
}
}'
````

#### 4. Review Submission

POST /submissions/{id}/review

Request Body
JSON
```
{
"approved": true,
"remarks": "All details verified"
}
```

#### 5. Get Submission History

GET /submissions/history/{id}