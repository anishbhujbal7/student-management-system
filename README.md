# Student Management System 🎓

A comprehensive **Spring Boot REST API** for managing students, teachers, and courses with proper authentication and many-to-many relationships. Built following industry best practices with clean architecture, DTOs, and proper error handling.

![Java](https://img.shields.io/badge/Java-17+-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.0+-green)
![MySQL](https://img.shields.io/badge/MySQL-8.0+-blue)
![Maven](https://img.shields.io/badge/Maven-3.6+-red)

---

## 🚀 Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 17+ | Core programming language |
| **Spring Boot** | 3.0+ | Application framework |
| **Spring Data JPA** | 3.0+ | Data access layer with Hibernate |
| **MySQL** | 8.0+ | Primary database |
| **Lombok** | Latest | Boilerplate code reduction |
| **Maven** | 3.6+ | Build automation and dependency management |

---

## ✨ Key Features

### Core Functionality
- 👩‍🎓 **Student Management**: Complete CRUD operations with course enrollment
- 👨‍🏫 **Teacher Management**: Full lifecycle management with course assignments  
- 📘 **Course Management**: Create, assign, and manage courses with relationships
- 🔑 **Unified Authentication**: Common login system for both students and teachers

### Technical Features
- 🔄 **Many-to-Many Relationships**: Proper JPA entity relationships
- 📦 **DTO Pattern**: Clean API responses avoiding circular references
- 🛡️ **Data Validation**: Input validation and error handling
- 🗄️ **Database Integration**: MySQL with Hibernate ORM
- 📊 **RESTful APIs**: Standard HTTP methods and status codes

### Relationship Model
```
Student ←→ Course ←→ Teacher
   ↑         ↑         ↑
Many-to-Many relationships between all entities
```

---

## 📌 API Documentation

### 🔐 Authentication

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| **POST** | `/auth/login` | Authenticate student or teacher | `LoginRequest` |

**Example Request:**
```json
{
  "email": "alice.johnson@example.com",
  "password": "alice123"
}
```

**Example Response:**
```json
{
  "success": true,
  "message": "Login successful",
  "userType": "STUDENT",
  "userId": 1
}
```

---

### 👩‍🎓 Student Management

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| **GET** | `/students` | Retrieve all students | — |
| **GET** | `/students/{id}` | Get student by ID | — |
| **POST** | `/students` | Create new student | `StudentRequest` |
| **PUT** | `/students/{id}` | Update student details | `StudentRequest` |
| **DELETE** | `/students/{id}` | Delete student | — |
| **POST** | `/students/{studentId}/course/{courseId}` | Enroll in course | — |

**Create Student Request:**
```json
{
  "name": "Alice Johnson",
  "email": "alice.johnson@example.com",
  "password": "alice123",
  "age": 20
}
```

**StudentDTO Response:**
```json
{
  "id": 1,
  "name": "Alice Johnson",
  "email": "alice.johnson@example.com",
  "age": 20,
  "courseIds": [101, 102],
  "enrolledCourses": [
    {
      "id": 101,
      "name": "Mathematics",
      "description": "Advanced Mathematics"
    }
  ]
}
```

---

### 👨‍🏫 Teacher Management

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| **GET** | `/teachers` | Retrieve all teachers | — |
| **GET** | `/teachers/{id}` | Get teacher by ID | — |
| **POST** | `/teachers` | Create new teacher | `TeacherRequest` |
| **PUT** | `/teachers/{id}` | Update teacher details | `TeacherRequest` |
| **DELETE** | `/teachers/{id}` | Delete teacher | — |

**Create Teacher Request:**
```json
{
  "name": "John Smith",
  "email": "john.smith@school.com",
  "password": "john123",
  "subject": "Mathematics"
}
```

**TeacherDTO Response:**
```json
{
  "id": 1,
  "name": "John Smith",
  "email": "john.smith@school.com",
  "subject": "Mathematics",
  "courseIds": [101, 103],
  "assignedCourses": [
    {
      "id": 101,
      "name": "Advanced Mathematics",
      "description": "Calculus and Linear Algebra"
    }
  ]
}
```

---

### 📘 Course Management

| Method | Endpoint | Description | Request Body |
|--------|----------|-------------|--------------|
| **GET** | `/courses` | Retrieve all courses | — |
| **GET** | `/courses/{id}` | Get course details | — |
| **POST** | `/courses/add/{teacherId}` | Create course and assign teacher | `CourseRequest` |
| **PUT** | `/courses/{id}` | Update course details | `CourseRequest` |
| **DELETE** | `/courses/{id}` | Delete course | — |
| **PUT** | `/courses/{courseId}/assign-teacher/{teacherId}` | Assign course to teacher | — |

**Create Course Request:**
```json
{
  "name": "Advanced Biology",
  "description": "Study of cellular biology and genetics",
  "credits": 3
}
```

**CourseDTO Response:**
```json
{
  "id": 101,
  "name": "Advanced Biology",
  "description": "Study of cellular biology and genetics",
  "credits": 3,
  "studentIds": [1, 2, 3],
  "teacherIds": [1],
  "enrolledStudents": [
    {
      "id": 1,
      "name": "Alice Johnson",
      "email": "alice.johnson@example.com"
    }
  ],
  "assignedTeachers": [
    {
      "id": 1,
      "name": "John Smith",
      "subject": "Biology"
    }
  ]
}
```

---

## ⚙️ Setup & Installation

### Prerequisites
- **Java 17+** installed
- **MySQL 8.0+** running
- **Maven 3.6+** installed
- **Git** for version control

### Step-by-Step Setup

1. **Clone the Repository**
   ```bash
   git clone https://github.com/anishbhujbal7/student-management-system.git
   cd student-management-system
   ```

2. **Create MySQL Database**
   ```sql
   CREATE DATABASE studentdb;
   CREATE USER 'student_user'@'localhost' IDENTIFIED BY 'student_pass';
   GRANT ALL PRIVILEGES ON studentdb.* TO 'student_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. **Configure Database Connection**
   
   Update `src/main/resources/application.properties`:
   ```properties
   # Database Configuration
   spring.datasource.url=jdbc:mysql://localhost:3306/studentdb
   spring.datasource.username=student_user
   spring.datasource.password=student_pass
   spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
   
   # JPA Configuration
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   spring.jpa.properties.hibernate.format_sql=true
   spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
   
   # Server Configuration
   server.port=8080
   server.servlet.context-path=/api
   
   # Logging
   logging.level.com.anish.studentmanagement=DEBUG
   ```

4. **Build and Run**
   ```bash
   # Using Maven
   mvn clean install
   mvn spring-boot:run
   
   # Or using Maven Wrapper
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```

5. **Verify Installation**
   - Open browser: `http://localhost:8080/api/students`
   - Should return an empty array `[]` if successful

---

## 🧪 Testing the API

### Using cURL

**Create a Student:**
```bash
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Johnson",
    "email": "alice@example.com",
    "password": "alice123",
    "age": 20
  }'
```

**Login:**
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "alice@example.com",
    "password": "alice123"
  }'
```

### Using Postman

Import the collection with these base URLs:
- **Base URL**: `http://localhost:8080/api`
- **Content-Type**: `application/json`

---

## 📁 Project Structure

```
student-management-system/
├── src/
│   ├── main/
│   │   ├── java/com/anish/studentmanagement/
│   │   │   ├── controller/          # REST Controllers
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── StudentController.java
│   │   │   │   ├── TeacherController.java
│   │   │   │   └── CourseController.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── StudentDTO.java
│   │   │   │   ├── TeacherDTO.java
│   │   │   │   └── CourseDTO.java
│   │   │   ├── entity/              # JPA Entities
│   │   │   │   ├── Student.java
│   │   │   │   ├── Teacher.java
│   │   │   │   └── Course.java
│   │   │   ├── repository/          # JPA Repositories
│   │   │   │   ├── StudentRepository.java
│   │   │   │   ├── TeacherRepository.java
│   │   │   │   └── CourseRepository.java
│   │   │   ├── service/             # Business Logic
│   │   │   │   ├── StudentService.java
│   │   │   │   ├── TeacherService.java
│   │   │   │   └── CourseService.java
│   │   │   └── StudentManagementApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql             # Sample data
│   └── test/                        # Unit tests
├── pom.xml                          # Maven dependencies
└── README.md
```

---

## 🔧 Configuration Options

### Database Profiles

**Development (H2 In-Memory):**
```properties
spring.profiles.active=dev
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true
```

**Production (MySQL):**
```properties
spring.profiles.active=prod
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb_prod
spring.jpa.hibernate.ddl-auto=validate
```

---

## 🛠️ Future Enhancements

### Phase 1 - Security & Authentication
- [ ] JWT token-based authentication
- [ ] Role-based access control (ADMIN, TEACHER, STUDENT)
- [ ] Password encryption with BCrypt
- [ ] Session management

### Phase 2 - Advanced Features
- [ ] Pagination and sorting for all endpoints
- [ ] Search and filtering capabilities
- [ ] File upload for profile pictures
- [ ] Email notifications for enrollment

### Phase 3 - API Documentation & Testing
- [ ] Swagger/OpenAPI 3.0 integration
- [ ] Comprehensive unit and integration tests
- [ ] API rate limiting
- [ ] Request/Response logging

### Phase 4 - Frontend & Deployment
- [ ] React.js frontend dashboard
- [ ] Docker containerization
- [ ] CI/CD pipeline with GitHub Actions
- [ ] Cloud deployment (AWS/Azure)

---

## 📊 Database Schema

```sql
-- Students Table
CREATE TABLE students (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    age INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Teachers Table  
CREATE TABLE teachers (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    subject VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Courses Table
CREATE TABLE courses (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    credits INT DEFAULT 3,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Many-to-Many Relationships
CREATE TABLE student_course (
    student_id BIGINT,
    course_id BIGINT,
    enrolled_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);

CREATE TABLE teacher_course (
    teacher_id BIGINT,
    course_id BIGINT,
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES teachers(id),
    FOREIGN KEY (course_id) REFERENCES courses(id)
);
```

---

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Anish Bhujbal**
- GitHub: [@anishbhujbal7](https://github.com/anishbhujbal7)
- LinkedIn: [Connect with me](https://www.linkedin.com/in/anish-bhujbal-2aa36b276/)
- Email: anishbhujbal11@gmail.com

---

## ⭐ Show Your Support

Give a ⭐️ if this project helped you learn Spring Boot!

---

