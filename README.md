# Hospital Appointment Management System

## Project Overview

The Hospital Appointment Management System is a full-stack web application developed using **Spring Boot**, **React.js**, and **PostgreSQL**. The system streamlines hospital administration by providing a centralized platform to manage users, departments, doctors, patients, and appointments.

The application implements secure authentication using **Spring Security** and **JSON Web Token (JWT)** authentication with role-based authorization to ensure that each user can access only the features permitted for their role.

---

## Features

### Authentication & Authorization

- User Registration
- User Login
- Forgot Password
- Change Password
- JWT Authentication
- Role-Based Authorization
- Password Encryption using Spring Security

### User Management

- Add User
- Update User
- Delete User
- View Users
- Search Users

### Department Management

- Add Department
- Update Department
- Delete Department
- View Departments
- Search Departments

### Doctor Management

- Add Doctor
- Update Doctor
- Delete Doctor
- View Doctors
- Search Doctors
- Assign Doctors to Departments

### Patient Management

- Add Patient
- Update Patient
- Delete Patient
- View Patients
- Search Patients

### Appointment Management

- Create Appointment
- Update Appointment
- Cancel Appointment
- View Appointment History

### Dashboard

- Total Users
- Total Departments
- Total Doctors
- Total Patients
- Total Appointments

---

## Technologies Used

### Backend

- Java (JDK 21)
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven
- PostgreSQL
- JWT Authentication

### Frontend

- React.js
- Vite
- React Router
- Axios
- Tailwind CSS
- Lucide React Icons

### Database

- PostgreSQL

---

## Project Structure

### Backend

```
HospitalAppointmentSystems
│
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.example.HospitalAppointmentSystem
│   │   │       ├── controller
│   │   │       ├── dto
│   │   │       ├── entity
│   │   │       ├── enums
│   │   │       ├── exception
│   │   │       ├── repository
│   │   │       ├── security
│   │   │       ├── service
│   │   │       └── HospitalAppointmentSystemApplication.java
│   │   └── resources
│   └── test
│
├── docker-compose.yml
├── pom.xml
└── README.md
```

### Frontend

```
HospitalAppointmentReact
│
├── public
├── src
│   ├── api
│   ├── assets
│   ├── components
│   ├── constants
│   ├── contexts
│   ├── hooks
│   ├── layouts
│   ├── pages
│   ├── routes
│   ├── services
│   ├── utils
│   ├── App.jsx
│   ├── main.jsx
│   └── index.css
│
├── .env
├── package.json
└── vite.config.js
```

---

## Prerequisites

Install the following software before running the project:

- Java JDK 21
- Node.js
- PostgreSQL
- Maven
- Git

---

## Database Setup

Create a PostgreSQL database.

```sql
CREATE DATABASE hospitaldb;
```

Configure the database connection in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/hospitaldb
spring.datasource.username=postgres
spring.datasource.password=your_password
```

---

## Backend Setup

Navigate to the backend folder.

```bash
cd HospitalAppointmentSystems
```

Run the application.

```bash
mvn spring-boot:run
```

Backend URL:

```
http://localhost:8080
```

---

## Frontend Setup

Navigate to the frontend folder.

```bash
cd HospitalAppointmentReact
```

Install dependencies.

```bash
npm install
```

Run the application.

```bash
npm run dev
```

Frontend URL:

```
http://localhost:5173
```

---

## REST API Overview

### Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/auth/register` | Register a new user |
| POST | `/auth/login` | Login and receive JWT token |
| POST | `/auth/forgot-password` | Reset password |
| POST | `/auth/change-password` | Change current password |
| GET | `/auth/me` | Get authenticated user's profile |

### Users

| Method | Endpoint |
|--------|----------|
| GET | `/users` |
| GET | `/users/{id}` |
| POST | `/users` |
| PUT | `/users/{id}` |
| DELETE | `/users/{id}` |

### Departments

| Method | Endpoint |
|--------|----------|
| GET | `/departments` |
| GET | `/departments/{id}` |
| POST | `/departments` |
| PUT | `/departments/{id}` |
| DELETE | `/departments/{id}` |

### Doctors

| Method | Endpoint |
|--------|----------|
| GET | `/doctors` |
| GET | `/doctors/{id}` |
| POST | `/doctors` |
| PUT | `/doctors/{id}` |
| DELETE | `/doctors/{id}` |

### Patients

| Method | Endpoint |
|--------|----------|
| GET | `/patients` |
| GET | `/patients/{id}` |
| POST | `/patients` |
| PUT | `/patients/{id}` |
| DELETE | `/patients/{id}` |

### Appointments

| Method | Endpoint |
|--------|----------|
| GET | `/appointments` |
| GET | `/appointments/{id}` |
| POST | `/appointments` |
| PUT | `/appointments/{id}` |
| DELETE | `/appointments/{id}` |

### Contacts

| Method | Endpoint |
|--------|----------|
| GET | `/contacts` |
| GET | `/contacts/{id}` |
| POST | `/contacts` |
| DELETE | `/contacts/{id}` |

---

## Security

The application uses Spring Security with JWT authentication to secure all REST API endpoints.

Three user roles are supported:

- Administrator
- Doctor
- Patient

Each role has different permissions based on the application's authorization rules.

---

# Screenshots

## Login Page

The Login page allows registered users to securely access the Hospital Appointment Management System using their email address and password. Authentication is implemented using Spring Security and JWT.

![Login Page](image-4.png)

---

## Admin Dashboard

The Administrator Dashboard provides an overview of the hospital system, including total users, doctors, patients, departments, and appointments. Administrators can quickly navigate to different management modules through the sidebar.

![Dashboard page](image-3.png)

---

## License

This project was developed for educational purposes.