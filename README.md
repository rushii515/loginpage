
# Login Module – ParentHook Internship

## Project Overview

This project is an Email OTP-based Login Module developed as part of my ParentHook internship assignment.

Users can register using their name, email address, and mobile number. Registered users can log in securely using a One-Time Password (OTP) sent to their email.

## Technologies Used

**Backend**
- Java 25
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate

**Frontend**
- HTML
- Tailwind CSS
- JavaScript

**Database**
- MySQL

**Tools**
- IntelliJ IDEA / VS Code
- Postman
- Git and GitHub
- Maven

## Features

1. User Registration
2. Email OTP Generation
3. OTP Delivery via Email
4. OTP Verification
5. Secure Session-based Authentication
6. Dashboard after successful login
7. Logout functionality
8. Responsive Login and Registration UI

## Project Structure

```text
loginmodule/
├── src/
│   └── main/
│       ├── java/com/parenthook/loginmodule/
│       │   ├── config/
│       │   ├── controller/
│       │   ├── entity/
│       │   ├── repository/
│       │   └── service/
│       └── resources/
│           ├── static/
│           │   └── index.html
│           └── application.properties
├── pom.xml
└── README.md
```

## How to Run the Project

1. Clone the repository.
2. Configure MySQL database.
3. Configure database and SMTP credentials using environment variables.
4. Open the project in VS Code or IntelliJ IDEA.
5. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

6. Open the browser:

```text
http://localhost:9999/
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/auth/register | Register a new user |
| POST | /api/auth/send-email-otp | Send email OTP |
| POST | /api/auth/verify-email-otp | Verify email OTP |
| GET | /api/auth/dashboard | Access dashboard |
| POST | /api/auth/logout | Logout user |

## Security

- OTP-based authentication.
- OTP expiration after 5 minutes.
- Session-based login.
- SMTP credentials and database passwords should not be committed to GitHub.

## Author

**Rushikesh Balu Mohite**

ParentHook Software Company – Internship Assignment

## Project Demo

Loom Video Demo: Coming Soon
