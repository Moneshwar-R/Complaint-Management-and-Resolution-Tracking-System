# Complaint Management System

A Spring Boot web application for managing complaints with role-based access control.

## Features

- **User Management**: Role-based authentication (Student, Faculty, Staff, Admin)
- **Complaint Submission**: Users can submit complaints with categories
- **Assignment System**: Admins can assign complaints to staff members
- **Status Tracking**: Real-time tracking of complaint resolution progress
- **Feedback System**: Users can provide feedback after complaint resolution

## Setup Instructions

### Prerequisites
- Java 21
- MySQL 8.0+
- Maven 3.6+

### Database Setup
1. Create MySQL database:
```sql
CREATE DATABASE complaint_management;
```

2. Update `application.properties` with your database credentials:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Running the Application
1. Clone the repository
2. Navigate to project directory
3. Run: `mvn spring-boot:run`
4. Access: `http://localhost:8080`

### Default Admin Account
- Username: `admin`
- Password: `admin123`

## User Roles

- **Student/Faculty**: Submit and track complaints
- **Staff**: View assigned complaints and update status
- **Admin**: Manage all complaints, assign to staff, view reports

## Technology Stack

- Spring Boot 3.5.7
- Spring Security
- Spring Data JPA
- Thymeleaf
- MySQL
- Bootstrap 5
- Lombok