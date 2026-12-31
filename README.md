<h1 align="center">Student Management System</h1>

<p align="center">
A Java Servlet-based web application for managing student records using JDBC and MySQL.
</p>

<p align="center">
<strong>Java | Servlets | JDBC | MySQL | HTML | Apache Tomcat</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Language-Java-orange?style=flat-square&logo=java" />
  <img src="https://img.shields.io/badge/Database-MySQL-blue?style=flat-square&logo=mysql" />
  <img src="https://img.shields.io/badge/Server-Apache%20Tomcat-yellow?style=flat-square&logo=apachetomcat" />
  <img src="https://img.shields.io/badge/IDE-Eclipse-purple?style=flat-square&logo=eclipseide" />
</p>

---

## About the Project

The Student Management System is a web-based application developed using Java Servlets, JDBC, MySQL, and HTML.

It provides an administrator interface to manage student information efficiently through CRUD (Create, Read, Update, Delete) operations.

The application also includes administrator registration, login authentication, session management, profile management, and duplicate record validation.

## Project Highlights

- Complete CRUD operations for student record management.
- Admin registration and login authentication.
- Session management using Java Servlet Filters.
- JDBC-based MySQL database integration.
- Duplicate record validation.
- Admin profile and account management.
- Application developed and tested using Apache Tomcat 9.

## Features

### Admin Management
- Admin Registration
- Admin Login and Authentication
- Admin Profile Management
- Update Admin Profile
- Delete Admin Account
- Session Management

### Student Management
- Add Student Details
- View All Students
- Search Student by ID
- Update Student Information
- Delete Student Records
- Duplicate Student Validation

### Additional Features
- Duplicate Admin Registration Validation
- Login Validation
- Session-Based Page Protection
- Improved Request Handling

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend Programming |
| Java Servlets | HTTP Request Handling |
| JDBC | Database Connectivity |
| MySQL | Database Management |
| HTML5 | Frontend Development |
| Apache Tomcat 9 | Servlet Container |
| Eclipse IDE | Development Environment |

## Application Screenshots

The following screenshots demonstrate the application's interface and functionality.

### 1. Registration and Login

<h4>01. Signup Page</h4>
<img src="screenshots/01_Signup_Page.png" width="700" alt="Signup Page">

<h4>02. Signup Successful</h4>
<img src="screenshots/02_Signup_Successful.png" width="700" alt="Signup Successful">

<h4>03. Duplicate Signup</h4>
<img src="screenshots/03_Duplicate_Signup.png" width="700" alt="Duplicate Signup">

<h4>04. Login Page</h4>
<img src="screenshots/04_Login_Page.png" width="700" alt="Login Page">

<h4>05. Wrong Password</h4>
<img src="screenshots/05_Wrong_Password.png" width="700" alt="Wrong Password">

<h4>06. Wrong Email</h4>
<img src="screenshots/06_Wrong_Email.png" width="700" alt="Wrong Email">

### 2. Student Management

<h4>07. Admin Home Page</h4>
<img src="screenshots/07_Admin_HomePage.png" width="700" alt="Admin Home Page">

<h4>08. Add Student</h4>
<img src="screenshots/08_Add_Student.png" width="700" alt="Add Student">

<h4>09. Duplicate Student</h4>
<img src="screenshots/09_Duplicate_Student.png" width="700" alt="Duplicate Student">

<h4>10. Student List</h4>
<img src="screenshots/10_Student_List.png" width="700" alt="Student List">

<h4>11. Find Student</h4>
<img src="screenshots/11_Find_Student.png" width="700" alt="Find Student">

<h4>12. Student Found</h4>
<img src="screenshots/12_Student_Found.png" width="700" alt="Student Found">

<h4>13. Student Not Found</h4>
<img src="screenshots/13_Student_Not_Found.png" width="700" alt="Student Not Found">

<h4>14. Edit Student</h4>
<img src="screenshots/14_Edit_Student.png" width="700" alt="Edit Student">

<h4>15. Student Updated</h4>
<img src="screenshots/15_Student_Updated.png" width="700" alt="Student Updated">

### 3. Admin Profile and Account Management

<h4>16. Admin Profile</h4>
<img src="screenshots/16_Admin_Profile.png" width="700" alt="Admin Profile">

<h4>17. Profile Updated</h4>
<img src="screenshots/17_Profile_Updated.png" width="700" alt="Profile Updated">

<h4>18. After Delete Student</h4>
<img src="screenshots/18_After_Delete_Student.png" width="700" alt="After Delete Student">

<h4>19. After Delete Account</h4>
<img src="screenshots/19_After_Delete_Account.png" width="700" alt="After Delete Account">

## Project Structure

```text
Student-Management-System/
│
├── src/
│   ├── AddStudent.java
│   ├── AddStudentFrontend.java
│   ├── Delete.java
│   ├── DeleteStudent.java
│   ├── DisplayAllStudents.java
│   ├── FindStudent.java
│   ├── HomePage.java
│   ├── Login.java
│   ├── Profile.java
│   ├── Signup.java
│   ├── Update.java
│   ├── Html.java
│   └── LoginFilter.java
│
├── WebContent/
│   ├── addStudent.html
│   ├── findStudent.html
│   ├── Login.html
│   ├── signup.html
│   └── updateStudent.html
│
├── screenshots/
│   └── Application screenshots
│
├── database.sql
├── CHANGES.md
├── .classpath
├── .project
├── .gitignore
└── README.md
```

## Database Configuration

1. Install and start MySQL Server.
2. Create the database required by the application.
3. Execute the SQL commands provided in `database.sql`.
4. Configure database connection details in the Java source files.
5. Add MySQL Connector/J to the project build path.

### JDBC Configuration Example

```java
String url = "jdbc:mysql://localhost:3306/students";
String username = "YOUR_MYSQL_USERNAME";
String password = "YOUR_MYSQL_PASSWORD";
```

## How to Run the Project

### Prerequisites
- JDK
- Eclipse IDE
- Apache Tomcat 9
- MySQL Server
- MySQL Connector/J

### Execution Steps

1. Install the required software.
2. Import the project into Eclipse IDE.
3. Configure Apache Tomcat 9 in Eclipse.
4. Start MySQL Server.
5. Create the required database.
6. Execute the `database.sql` file.
7. Configure database credentials in the Java source files.
8. Add MySQL Connector/J to the project build path.
9. Run the project on the Tomcat server.
10. Open the application in your web browser using the deployed application URL.

## Functional Improvements

- Fixed student update functionality.
- Fixed admin profile update functionality.
- Improved login request handling.
- Added session-based page protection.
- Prevented password display in the student list.
- Added duplicate record validation.
- Improved account deletion behavior.

## Testing

The application was manually tested to verify its functionality and validate different user scenarios.

### Testing Scenarios

- Admin registration with valid and duplicate details.
- Login with valid and invalid credentials.
- Adding student records.
- Duplicate student record validation.
- Searching for existing and non-existing students.
- Updating student information.
- Deleting student records.
- Updating and deleting admin profiles.
- Session-based page access validation.

## Security Limitations

This project is an educational implementation and is not production-ready.

- Passwords are not securely hashed.
- Authorization rules require further improvement.
- Registration and administrative access need stronger security controls.
- Additional security testing is required before real-world deployment.

## Future Enhancements

- Implement secure password hashing.
- Introduce role-based access control.
- Add admin logout functionality.
- Develop a responsive user interface.
- Improve input validation and exception handling.
- Deploy the application to a cloud platform.

## Learning Outcomes

- Java Programming and Object-Oriented Programming.
- Java Servlet-based Web Application Development.
- JDBC Database Connectivity.
- MySQL Database Operations.
- CRUD Operations.
- HTML Form Handling.
- Session Management.
- Web Application Deployment using Apache Tomcat.

## Author

**Santhoshini Poladi**

- GitHub: https://github.com/Santhoshini309
- LinkedIn: https://www.linkedin.com/in/santhoshini-poladi/

---

<p align="center">
<strong>Thank you for visiting my project!</strong>
</p>
