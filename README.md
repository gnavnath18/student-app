# Student Management System

A comprehensive Spring Boot application demonstrating full-stack development skills with Java, Spring Framework, JPA, MySQL, and modern web technologies.

## 🚀 Features

### Core Functionality
- **CRUD Operations**: Create, Read, Update, Delete student records
- **Advanced Search**: Filter students by course, marks, and name
- **Data Analytics**: View statistics and export data
- **Modern UI**: Responsive design with intuitive user interface

### Technical Features
- **RESTful API**: Complete REST endpoints with proper HTTP status codes
- **Layered Architecture**: Controller → Service → Repository pattern
- **Data Validation**: Comprehensive input validation and error handling
- **Database Integration**: MySQL with JPA/Hibernate
- **Unit Testing**: Comprehensive test coverage with Mockito

## 🛠️ Technology Stack

### Backend
- **Java 17**
- **Spring Boot 3.5.3**
- **Spring Data JPA**
- **MySQL Database**
- **Spring Web**
- **Spring Actuator**

### Frontend
- **HTML5**
- **CSS3** (Modern styling with gradients and animations)
- **JavaScript** (ES6+ with Fetch API)
- **Responsive Design**

### Testing
- **JUnit 5**
- **Mockito**
- **Spring Boot Test**

## 📋 Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## 🗄️ Database Setup

1. Create MySQL database:
```sql
CREATE DATABASE student_db;
```

2. Update `application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## 🚀 Running the Application

1. **Clone the repository**
```bash
git clone <repository-url>
cd student-app
```

2. **Build the project**
```bash
mvn clean install
```

3. **Run the application**
```bash
mvn spring-boot:run
```

4. **Access the application**
   - Main page: http://localhost:8080/index.html
   - Add student: http://localhost:8080/add.html
   - Update student: http://localhost:8080/update.html
   - Delete student: http://localhost:8080/delete.html

## 📚 API Documentation

### Base URL
```
http://localhost:8080/students
```

### Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/students` | Get all students |
| GET | `/students/{id}` | Get student by ID |
| POST | `/students` | Create new student |
| PUT | `/students/{id}` | Update student |
| DELETE | `/students/{id}` | Delete student |
| GET | `/students/course/{course}` | Get students by course |
| GET | `/students/marks-above/{threshold}` | Get students with marks above threshold |
| GET | `/students/average-marks/{course}` | Get average marks by course |

### Request/Response Examples

#### Create Student
```http
POST /students
Content-Type: application/json

{
  "name": "John Doe",
  "age": 20,
  "course": "Computer Science",
  "marks": 85
}
```

#### Update Student
```http
PUT /students/1
Content-Type: application/json

{
  "name": "John Updated",
  "marks": 95
}
```

## 🏗️ Project Structure

```
student-app/
├── src/
│   ├── main/
│   │   ├── java/com/student_app/
│   │   │   ├── controller/
│   │   │   │   └── studentcontroller.java
│   │   │   ├── service/
│   │   │   │   └── studentservice.java
│   │   │   ├── repository/
│   │   │   │   └── studentrepository.java
│   │   │   ├── model/
│   │   │   │   └── student.java
│   │   │   └── StudentAppApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── index.html
│   │       │   ├── add.html
│   │       │   ├── update.html
│   │       │   └── delete.html
│   │       └── application.properties
│   └── test/
│       └── java/com/student_app/
│           └── service/
│               └── StudentServiceTest.java
├── pom.xml
└── README.md
```

## 🧪 Testing

Run the test suite:
```bash
mvn test
```

The project includes comprehensive unit tests covering:
- Service layer business logic
- Input validation
- Error handling
- CRUD operations

## 🎨 UI Features

### Modern Design
- **Responsive Layout**: Works on desktop, tablet, and mobile
- **Gradient Backgrounds**: Modern visual appeal
- **Interactive Elements**: Hover effects and transitions
- **Color-coded Feedback**: Success, warning, and error states

### User Experience
- **Real-time Search**: Filter students as you type
- **Data Export**: Download student data as CSV
- **Statistics Dashboard**: View key metrics
- **Form Validation**: Client-side and server-side validation

## 🔧 Configuration

### Application Properties
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=root
spring.datasource.password=your_password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Server Configuration
server.port=8080
```

## 🚀 Deployment

### Local Development
```bash
mvn spring-boot:run
```

### Production Build
```bash
mvn clean package
java -jar target/student-app-0.0.1-SNAPSHOT.jar
```

## 📊 Database Schema

```sql
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(255) NOT NULL,
    marks INT NOT NULL
);
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📝 License

This project is licensed under the MIT License.

## 👨‍💻 Author

[Your Name] - [your.email@example.com]

---

**Note**: This project demonstrates comprehensive Spring Boot development skills including RESTful APIs, database integration, modern UI design, and proper testing practices.
