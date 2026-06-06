# LeaveManagmentBackend

## Overview
The Leave Management Backend is a Spring Boot application designed to manage employee leave requests, attendance, and user authentication. It integrates various technologies such as Kafka, Java Mail, and JWT for secure and efficient operations.

## Controllers

### EmployeeController
- **Endpoints**:
  - `GET /leave/employee`: Fetch all employees.
  - `GET /leave/employee/id/{employeeId}`: Fetch an employee by ID.
  - `POST /leave/employee/add`: Add a new employee.
- **Service Used**: `EmployeeService`

### LeaveBalanceController
- **Endpoints**:
  - `GET /leave/balance`: Fetch all leave balances.
  - `GET /leave/balance/employee/{emailId}`: Fetch leave balance by employee email ID.
  - `POST /leave/balance/add`: Add a new leave balance.
- **Service Used**: `LeaveBalanceService`

### AuthController
- **Endpoints**:
  - `POST /auth/signUp`: Sign up a new user.
  - `POST /auth/change/password`: Change user password.
- **Service Used**: `AuthService`

### LeaveRequestController
- **Endpoints**:
  - `GET /leave/request`: Fetch all leave requests.
  - `GET /leave/request/employee/{emailId}`: Fetch leave requests by employee email ID.
  - `POST /leave/request/add`: Add a new leave request.
  - `PATCH /leave/request/update/{leaveRequestId}`: Update a leave request.
- **Service Used**: `LeaveRequestService`

### AttendanceController
- **Endpoints**:
  - `POST /leave/attendance/add`: Mark attendance.
  - `GET /leave/attendance/{emailId}`: Fetch attendance history by email ID.
- **Service Used**: `AttendanceService`

### AdminController
- **Endpoints**:
  - `GET /api/user/admin/dashboard`: Admin dashboard.

### LoginController
- **Endpoints**:
  - `POST /auth/logIn`: Log in a user.
- **Service Used**: `AuthService`

### UserController
- **Endpoints**:
  - `GET /leave/user/dashboard/{emailId}`: Fetch user dashboard data.
  - `POST /leave/user/add`: Add a new user.
- **Service Used**: `UserDashboardService`

## Services

### AuthService
- Handles user authentication and authorization.
- Integrates with `JwtService` for token generation and validation.
- Manages user sign-up and password changes.

### LeaveBalanceService
- Manages leave balance data.
- Fetches and updates leave balances for employees.

### UserDetailsServiceImpl
- Implements `UserDetailsService` for Spring Security.
- Loads user details for authentication.

### AttendanceService
- Handles attendance marking and retrieval.
- Validates captcha and ensures attendance is recorded accurately.

### JwtService
- Generates and validates JWT tokens.
- Uses HMAC-SHA256 for secure token signing.

### EmployeeService
- Manages employee data.
- Fetches and updates employee details.

### LeaveRequestService
- Handles leave request operations.
- Sends leave request messages to Kafka topic `Leave-Request-Topic-v2`.

### UserDashboardService
- Manages user dashboard data.
- Fetches and adds user details.

## Key Technologies

### Kafka
- Used for asynchronous messaging.
- `LeaveRequestService` sends leave request events to Kafka topics.

### Java Mail
- Enables email notifications for leave requests and approvals.

### JWT (JSON Web Tokens)
- Used for secure authentication.
- `JwtService` handles token creation and validation.

## Application Configuration
- **Spring Boot**: Framework for building the application.
- **Swagger**: API documentation.
- **H2 Database**: In-memory database for development.
- **Spring Security**: Secures endpoints and manages authentication.

## How to Run
1. Clone the repository.
2. Navigate to the project directory.
3. Run `mvn spring-boot:run` to start the application.
4. Access the application at `http://localhost:8080`.

## Future Enhancements
- Add email notifications for leave approvals.
- Implement role-based access control.
- Enhance Kafka integration for real-time updates.