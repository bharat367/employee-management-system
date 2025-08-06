# Employee Management System

A Spring Boot web application for managing employee records with user authentication and authorization.

## Features

- User registration and login with Spring Security
- CRUD operations for employee management
- Pagination and sorting for employee list
- Responsive UI using Bootstrap
- MySQL database integration
- Role-based access control

## Technology Stack

- Java 21
- Spring Boot 3.5.4
- Spring Security
- Spring Data JPA
- Thymeleaf template engine
- MySQL Database
- Bootstrap
- Maven

## Prerequisites

- JDK 21 or later
- Maven 3.x
- MySQL Server

## Configuration

Update the database configuration in `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/demo
spring.datasource.username=root
spring.datasource.password=Your Password
```

## Installation & Running

1. Clone the repository:
```bash
git clone <repository-url>
```

2. Navigate to the project directory:
```bash
cd employee-management-system
```

3. Run the application using Maven:
```bash
mvn spring-boot:run
```

4. Access the application at: `http://localhost:8080`

## Project Structure

```
src/main/
├── java/com/javs/ems/
│   ├── config/
│   │   └── SecurityConfiguration.java
│   ├── controller/
│   │   ├── EmployeeController.java
│   │   ├── MainController.java
│   │   └── UserRegistrationController.java
│   ├── dto/
│   │   └── UserRegistrationDto.java
│   ├── model/
│   │   ├── Employee.java
│   │   ├── Role.java
│   │   └── User.java
│   ├── repository/
│   │   ├── EmployeeRepository.java
│   │   ├── RoleRepository.java
│   │   └── UserRepository.java
│   ├── service/
│   │   ├── EmployeeService.java
│   │   ├── EmployeeServiceImpl.java
│   │   ├── UserService.java
│   │   └── UserServiceImpl.java
│   └── EmsApplication.java
└── resources/
    ├── templates/
    │   ├── index.html
    │   ├── login.html
    │   ├── new_employee.html
    │   ├── registration.html
    │   └── update_employee.html
    └── application.properties
```

## Features Breakdown

1. **User Management**
   - Registration with email and password
   - Role-based authorization
   - Secure login/logout functionality

2. **Employee Management**
   - View list of employees
   - Add new employees
   - Update existing employee details
   - Delete employees
   - Pagination for employee list
   - Sorting by different fields

3. **Security**
   - Password encryption using BCrypt
   - Protected routes
   - Session management