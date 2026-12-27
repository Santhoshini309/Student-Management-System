<h1 align="center">Student Management System</h1>

<p align="center">
  A Java Servlet-based Student Management System using JDBC, MySQL, and HTML.
</p>

<h2>About the Project</h2>

<p>
  The Student Management System is a web-based application developed using Java Servlets, JDBC, MySQL, and HTML. It allows administrators to manage student records efficiently through CRUD operations.
</p>

<h2>Features</h2>

<ul>
  <li>Admin Registration</li>
  <li>Admin Login and Authentication</li>
  <li>Add Student Details</li>
  <li>View All Students</li>
  <li>Search Student by ID</li>
  <li>Update Student Information</li>
  <li>Delete Student Records</li>
  <li>Admin Profile Management</li>
  <li>Delete Admin Account</li>
  <li>Duplicate Record Validation</li>
  <li>Session Management</li>
</ul>

<h2>Technologies Used</h2>

<table>
  <tr>
    <th>Technology</th>
    <th>Purpose</th>
  </tr>
  <tr>
    <td>Java</td>
    <td>Backend Programming</td>
  </tr>
  <tr>
    <td>Java Servlets</td>
    <td>Request Handling</td>
  </tr>
  <tr>
    <td>JDBC</td>
    <td>Database Connectivity</td>
  </tr>
  <tr>
    <td>MySQL</td>
    <td>Database Management</td>
  </tr>
  <tr>
    <td>HTML5</td>
    <td>Frontend Development</td>
  </tr>
  <tr>
    <td>Apache Tomcat</td>
    <td>Web Server</td>
  </tr>
  <tr>
    <td>Eclipse IDE</td>
    <td>Development Environment</td>
  </tr>
</table>

<h2>Application Screenshots</h2>

<h3>1. Registration and Login</h3>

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

<h3>2. Student Management</h3>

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

<h3>3. Admin Profile and Account Management</h3>

<h4>16. Admin Profile</h4>
<img src="screenshots/16_Admin_Profile.png" width="700" alt="Admin Profile">

<h4>17. Profile Updated</h4>
<img src="screenshots/17_Profile_Updated.png" width="700" alt="Profile Updated">

<h4>18. After Delete Student</h4>
<img src="screenshots/18_After_Delete_Student.png" width="700" alt="After Delete Student">

<h4>19. After Delete Account</h4>
<img src="screenshots/19_After_Delete_Account.png" width="700" alt="After Delete Account">

<h2>Project Structure</h2>

<pre>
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
│   ├── 01_Signup_Page.png
│   ├── 02_Signup_Successful.png
│   ├── 03_Duplicate_Signup.png
│   ├── 04_Login_Page.png
│   ├── 05_Wrong_Password.png
│   ├── 06_Wrong_Email.png
│   ├── 07_Admin_HomePage.png
│   ├── 08_Add_Student.png
│   ├── 09_Duplicate_Student.png
│   ├── 10_Student_List.png
│   ├── 11_Find_Student.png
│   ├── 12_Student_Found.png
│   ├── 13_Student_Not_Found.png
│   ├── 14_Edit_Student.png
│   ├── 15_Student_Updated.png
│   ├── 16_Admin_Profile.png
│   ├── 17_Profile_Updated.png
│   ├── 18_After_Delete_Student.png
│   └── 19_After_Delete_Account.png
│
├── database.sql
├── CHANGES.md
├── .classpath
├── .project
├── .gitignore
└── README.md
</pre>

<h2>Database Configuration</h2>

<ol>
  <li>Install and start MySQL Server.</li>
  <li>Create the database required by the application.</li>
  <li>Execute the SQL commands provided in database.sql.</li>
  <li>Configure database connection details in the Java source files.</li>
  <li>Add MySQL Connector/J to the project build path.</li>
</ol>

<h3>Example JDBC Configuration</h3>

<pre>
String url = "jdbc:mysql://localhost:3306/students";
String username = "root";
String password = "root";
</pre>

<h2>How to Run the Project</h2>

<ol>
  <li>Install JDK.</li>
  <li>Install Eclipse IDE.</li>
  <li>Install Apache Tomcat 9.</li>
  <li>Install MySQL Server.</li>
  <li>Import the project into Eclipse.</li>
  <li>Configure Tomcat Server in Eclipse.</li>
  <li>Create and configure the MySQL database.</li>
  <li>Add the MySQL Connector/J library.</li>
  <li>Run the project on the Tomcat server.</li>
  <li>Open the application in your browser.</li>
</ol>

<h2>Functional Improvements</h2>

<ul>
  <li>Fixed student update functionality.</li>
  <li>Fixed admin profile update functionality.</li>
  <li>Improved login request handling.</li>
  <li>Added session-based page protection.</li>
  <li>Prevented password display in the student list.</li>
  <li>Added duplicate record validation.</li>
  <li>Improved account deletion behavior.</li>
</ul>

<h2>Security Limitations</h2>

<p>
  This project is an educational implementation and is not production-ready.
</p>

<ul>
  <li>Passwords are not securely hashed.</li>
  <li>Authorization rules need further improvement.</li>
  <li>Registration and administrative access require stronger security controls.</li>
  <li>Additional security testing is required before real-world deployment.</li>
</ul>

<h2>Future Enhancements</h2>

<ul>
  <li>Secure password hashing.</li>
  <li>Role-based access control.</li>
  <li>Admin logout functionality.</li>
  <li>Responsive user interface.</li>
  <li>Improved validation and exception handling.</li>
  <li>Cloud deployment.</li>
</ul>

<h2>Learning Outcomes</h2>

<ul>
  <li>Java Programming and Object-Oriented Concepts</li>
  <li>Servlet-Based Web Application Development</li>
  <li>JDBC Database Connectivity</li>
  <li>MySQL Database Operations</li>
  <li>CRUD Operations</li>
  <li>HTML Form Handling</li>
  <li>Session Management</li>
  <li>Web Application Deployment using Apache Tomcat</li>
</ul>

<h2>Author</h2>

<p><strong>Santhoshini Poladi</strong></p>

<p>
  GitHub:
  <a href="https://github.com/Santhoshini309">Santhoshini309</a>
</p>

<p>
  LinkedIn:
  <a href="https://www.linkedin.com/in/santhoshini-poladi/">Santhoshini Poladi</a>
</p>

<hr>

<p align="center">
  <strong>Thank you for visiting this project!</strong>
</p>
