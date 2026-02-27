## How to Run the Student Management System

### 1. Start MySQL and create the database / table

In MySQL, run:

```sql
CREATE DATABASE IF NOT EXISTS student_db;

USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(100) NOT NULL
);
```

Make sure your MySQL user and password are:

- Username: `root`
- Password: `Mihir@2004`

and that MySQL is listening on `127.0.0.1:3306`.

### 2. Build the project

Open a terminal in the `student-management-system` folder and run:

```bash
mvn clean package
```

This will download dependencies and build the project.

### 3. Run the Spring Boot application

From the same folder, run either:

```bash
mvn spring-boot:run
```

or (after a successful build):

```bash
java -jar target/student-management-system-0.0.1-SNAPSHOT.jar
```

The server will start on port `8080`.

### 4. Test the API with Postman

Base URL: `http://localhost:8080/students`

Examples:

- **Create student (POST)** `http://localhost:8080/students`

  Body (JSON):

  ```json
  {
    "name": "Mihir",
    "email": "mihir@example.com",
    "age": 21,
    "course": "Computer Engineering"
  }
  ```

- **Get all students (GET)** `http://localhost:8080/students`
- **Get one student (GET)** `http://localhost:8080/students/{id}`
- **Update student (PUT)** `http://localhost:8080/students/{id}`
- **Delete student (DELETE)** `http://localhost:8080/students/{id}`

