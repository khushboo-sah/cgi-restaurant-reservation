## How to Run the Project

### Prerequisites

Make sure the following tools are installed:

- Java 21
- Maven
- Docker (optional)

---

### Run Backend (Spring Boot)

1. Navigate to the backend folder:

cd backend

2. Build the project:

mvn clean install

3. Run the Spring Boot application:

mvn spring-boot:run

The backend server will start on:

http://localhost:8080

---

### Run Frontend

Open the frontend folder and open the file:

frontend/index.html

You can open it directly in your browser.

---

### Run with Docker

1. Build Docker image:

docker build -t restaurant-reservation .

2. Run container:

docker run -p 8080:8080 restaurant-reservation

Then open in browser:

http://localhost:8080

---

### API Endpoints

Get all tables

GET /tables

Recommend table

GET /recommend?people=2&zone=window