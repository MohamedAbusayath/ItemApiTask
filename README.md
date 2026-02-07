# Item Management REST API

A simple Java Spring Boot backend application that provides RESTful APIs to manage a collection of items.

This project was developed as a sample task to demonstrate:
- REST API development
- In-memory data storage
- Input validation
- Basic backend architecture

---

## Tech Stack

- Java 17
- Spring Boot
- Maven
- Jakarta Validation

---

## Features

- Add a new item
- Get item by ID
- Get all items
- In-memory storage (no database)
- Input validation

---

## Item Model

Each item contains:

- id (auto generated)
- name (required)
- description (required)

Example JSON:

{
  "name": "Laptop",
  "description": "Gaming laptop"
}

---

## API Endpoints

### 1. Add Item
POST /items/add

Request Body:
{
  "name": "Phone",
  "description": "Android mobile"
}

Response:
201 Created

---

### 2. Get Item by ID
GET /items/get/{id}

Example:
GET /items/get/1

Response:
200 OK

---

### 3. Get All Items
GET /items/getAll

Response:
200 OK

Returns list of all items.

---

## Run Locally

### Step 1
Clone the repository

git clone <https://github.com/MohamedAbusayath/ItemManagementTask>

### Step 2
Go to project folder

cd item-api

### Step 3
Run application

mvn spring-boot:run

Server starts at:
http://localhost:8080

---

## Test Using Postman or Curl

Add item:

curl -X POST http://localhost:8080/items/add \
-H "Content-Type: application/json" \
-d "{\"name\":\"Laptop\",\"description\":\"Gaming laptop\"}"

Get item:

curl http://localhost:8080/items/get/1

---


## Notes

- Uses in-memory storage (data resets when server restarts)
- No database required
- Designed for demonstration purposes only

---

## Author

Mohamed Abusayath S
