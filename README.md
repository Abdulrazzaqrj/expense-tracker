# Smart Expense Tracker API

## Project Overview

Smart Expense Tracker API is a RESTful web service built using Java Spring Boot. It allows users to manage personal expenses without using a database. Expense data is stored in memory.

## Features

- Add a new expense
- View all expenses
- Filter expenses by category
- Calculate total expenses (overall and by category)
- Delete an expense
- Request validation
- Global exception handling

## Technology Stack

- Java 21
- Spring Boot
- Maven
- Spring Validation
- JUnit 5

## Project Structure

```
src/
 ├── main/
 │   ├── java/
 │   └── resources/
 └── test/
     └── java/
```

## Installation

Clone the repository:

```bash
git clone <repository-url>
```

Navigate to the project:

```bash
cd expense-tracker
```

Install dependencies:

```bash
mvn clean install
```

## Run the Server

```bash
mvn spring-boot:run
```

The application runs at:

```
http://localhost:8080
```

## Run Tests

```bash
mvn test
```

## API Endpoints

### Add Expense

```
POST /expenses
```

Example Request

```json
{
  "title": "Lunch",
  "amount": 250,
  "category": "Food",
  "date": "2026-08-01"
}
```

### View All Expenses

```
GET /expenses
```

### Filter by Category

```
GET /expenses/category/{category}
```

Example

```
GET /expenses/category/Food
```

### Expense Summary

```
GET /expenses/summary
```

### Delete Expense

```
DELETE /expenses/{id}
```