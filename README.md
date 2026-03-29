# Barangay Election Management System (BEMS)

A complete web-based election management system built with Java Servlet + JSP, MySQL, and Bootstrap 5.

## Technology Stack

- **Backend:** Java Servlet + JSP
- **Database:** MySQL 8.0
- **Server:** Apache Tomcat 8.5
- **Frontend:** Bootstrap 5, HTML5, CSS3, JavaScript
- **Architecture:** MVC Pattern
- **Database Access:** JDBC (no Maven, no Spring Boot)

## Features

### 1. Authentication System
- Admin/Staff login with role-based access
- Voter login (only approved voters)
- Password hashing using SHA-256
- Session management
- Secure logout

### 2. Admin Dashboard
- Total voters count
- Total candidates count
- Total votes cast
- Election status (Open/Closed)
- Open/Close voting controls

### 3. Candidate Management
- Add, edit, delete candidates
- Upload candidate photos
- Manage positions: Punong Barangay, Kagawad, SK Chairperson
- Partylist and agenda information

### 4. Voter Registration
- Public registration form
- Upload ID proof (image)
- Automatic pending status
- Email and contact validation

### 5. Voter Verification
- Pending, Approved, Denied tabs
- View voter details in modal
- Approve/Deny functionality
- ID proof verification

### 6. Voter Management
- View all voters
- Edit voter information
- Delete voters
- Track voting status

### 7. Ballot System
- Position-based voting:
  - Punong Barangay: Select 1 (radio)
  - Kagawad: Select 1-7 (checkbox)
  - SK Chairperson: Select 1 (radio)
- Client-side and server-side validation
- One-time voting enforcement

### 8. Voting Logic
- Each voter can vote only once
- Automatic voter status update after voting
- Prevent duplicate voting
- Transaction-based vote casting

### 9. Election Results
- Live vote counting
- Candidate photos and information
- Vote tallies by position
- Admin printable results page
- Voter results view (after voting)

### 10. User Management
- Add admin/staff users
- Edit user information
- Delete users
- Reset passwords

### 11. Audit Log System
- Track all system activities:
  - Login/Logout
  - Voting actions
  - Candidate changes
  - Voter approval/denial
- IP address logging
- Timestamp tracking

### 12. Election Control
- Open/Close voting toggle
- Real-time status updates
- Prevent voting when closed

## Project Structure

```
BEMS/
├── src/
│   └── com/
│       └── bems/
│           ├── dao/
│           │   ├── AuditLogDAO.java
│           │   ├── CandidateDAO.java
│           │   ├── ElectionSettingsDAO.java
│           │   ├── UserDAO.java
│           │   ├── VoteDAO.java
│           │   └── VoterDAO.java
│           ├── model/
│           │   ├── AuditLog.java
│           │   ├── Candidate.java
│           │   ├── User.java
│           │   ├── Vote.java
│           │   └── Voter.java
│           ├── servlet/
│           │   ├── AdminDashboardServlet.java
│           │   ├── AdminLoginServlet.java
│           │   ├── AdminResultsServlet.java
│           │   ├── AuditLogServlet.java
│           │   ├── BallotServlet.java
│           │   ├── CandidateManagementServlet.java
│           │   ├── CastVoteServlet.java
│           │   ├── ElectionControlServlet.java
│           │   ├── LogoutServlet.java
│           │   ├── ResultsServlet.java
│           │   ├── UserManagementServlet.java
│           │   ├── VoterDashboardServlet.java
│           │   ├── VoterLoginServlet.java
│           │   ├── VoterManagementServlet.java
│           │   ├── VoterRegistrationServlet.java
│           │   └── VoterVerificationServlet.java
│           └── util/
│               ├── DatabaseConnection.java
│               ├── FileUploadUtil.java
│               └── PasswordUtil.java
├── WebContent/
│   ├── assets/
│   │   ├── css/
│   │   ├── js/
│   │   └── uploads/
│   ├── WEB-INF/
│   │   ├── views/
│   │   │   ├── admin/
│   │   │   │   ├── audit-logs.jsp
│   │   │   │   ├── candidates.jsp
│   │   │   │   ├── dashboard.jsp
│   │   │   │   ├── results.jsp
│   │   │   │   ├── users.jsp
│   │   │   │   ├── voter-verification.jsp
│   │   │   │   └── voters.jsp
│   │   │   ├── common/
│   │   │   │   ├── footer.jsp
│   │   │   │   └── header.jsp
│   │   │   └── voter/
│   │   │       ├── ballot.jsp
│   │   │       ├── dashboard.jsp
│   │   │       └── results.jsp
│   │   └── web.xml
│   ├── index.jsp
│   ├── login.jsp
│   ├── register.jsp
│   └── voter_login.jsp
└── database.sql
```

## Installation and Setup Instructions

### Prerequisites

1. **Java Development Kit (JDK) 8 or higher**
   - Download from: https://www.oracle.com/java/technologies/downloads/
   - Set JAVA_HOME environment variable

2. **Eclipse IDE for Java EE Developers**
   - Download from: https://www.eclipse.org/downloads/
   - Choose "Eclipse IDE for Enterprise Java and Web Developers"

3. **Apache Tomcat 8.5**
   - Download from: https://tomcat.apache.org/download-80.cgi
   - Extract to a directory (e.g., C:\apache-tomcat-8.5.x)

4. **MySQL Server 8.0**
   - Download from: https://dev.mysql.com/downloads/mysql/
   - Install and set root password as "root" (or update DatabaseConnection.java)

5. **MySQL JDBC Driver (Connector/J)**
   - Download from: https://dev.mysql.com/downloads/connector/j/
   - Download the Platform Independent ZIP file

### Step-by-Step Setup

#### Step 1: Configure Tomcat in Eclipse

1. Open Eclipse IDE
2. Go to **Window → Preferences → Server → Runtime Environments**
3. Click **Add**
4. Select **Apache Tomcat v8.5** → Click **Next**
5. Browse to your Tomcat installation directory
6. Click **Finish**

#### Step 2: Create Database

1. Open MySQL Command Line Client or MySQL Workbench
2. Login with root user
3. Execute the `database.sql` file:
   ```sql
   source /path/to/database.sql
   ```
   Or copy and paste the entire content of `database.sql` and execute it

4. Verify database creation:
   ```sql
   USE barangay_election;
   SHOW TABLES;
   ```

#### Step 3: Import Project into Eclipse

1. Open Eclipse IDE
2. Go to **File → New → Dynamic Web Project**
3. Project name: `BEMS`
4. Target runtime: **Apache Tomcat v8.5**
5. Dynamic web module version: **3.1**
6. Click **Finish**

7. Copy all project files:
   - Copy `src/` folder contents to Eclipse project `src/` folder
   - Copy `WebContent/` folder contents to Eclipse project `WebContent/` folder

#### Step 4: Add MySQL JDBC Driver

1. Copy `mysql-connector-java-8.x.x.jar` to `WebContent/WEB-INF/lib/` folder
2. If the `lib` folder doesn't exist, create it
3. Right-click the project → **Refresh**

#### Step 5: Configure Database Connection

1. Open `src/com/bems/util/DatabaseConnection.java`
2. Update the following if needed:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/barangay_election?useSSL=false&serverTimezone=UTC";
   private static final String USERNAME = "root";
   private static final String PASSWORD = "root";
   ```

#### Step 6: Build and Deploy

1. Right-click the project → **Properties**
2. Go to **Project Facets**
3. Ensure **Java** and **Dynamic Web Module** are checked
4. Click **Apply and Close**

5. Right-click the project → **Run As → Run on Server**
6. Select **Tomcat v8.5 Server**
7. Click **Finish**

#### Step 7: Access the Application

1. Open your web browser
2. Navigate to: `http://localhost:8080/BEMS/`
3. You should see the home page with three options:
   - Admin/Staff Login
   - Voter Login
   - New Voter Registration

## Default Login Credentials

### Admin Account
- **Username:** admin
- **Password:** admin123

### Test Voter Account (After Registration and Approval)
- Register a new voter through the registration page
- Login as admin
- Go to Voter Verification
- Approve the voter
- Login with the voter credentials

## Usage Guide

### For Admin/Staff

1. **Login**
   - Go to Admin/Staff Login
   - Enter credentials (admin/admin123)

2. **Manage Candidates**
   - Navigate to Candidates
   - Click "Add Candidate"
   - Fill in details and upload photo
   - Submit

3. **Verify Voters**
   - Navigate to Voter Verification
   - View pending voters
   - Click "View" to see details and ID proof
   - Click "Approve" or "Deny"

4. **Control Election**
   - Go to Dashboard
   - Click "Open Voting" to start election
   - Click "Close Voting" to end election

5. **View Results**
   - Navigate to Election Results
   - View vote counts for all candidates
   - Click "Print Results" for printable version

6. **Manage Users**
   - Navigate to User Management
   - Add new admin/staff users
   - Edit or delete existing users
   - Reset passwords

7. **View Audit Logs**
   - Navigate to Audit Logs
   - View all system activities
   - Track user actions and timestamps

### For Voters

1. **Register**
   - Go to New Voter Registration
   - Fill in all required information
   - Upload ID proof (image)
   - Submit and wait for approval

2. **Login**
   - After approval, go to Voter Login
   - Enter your credentials

3. **Cast Vote**
   - Ensure voting is open
   - Navigate to "Cast Vote"
   - Select candidates:
     - 1 Punong Barangay
     - 1-7 Kagawad
     - 1 SK Chairperson
   - Review selections
   - Submit vote

4. **View Results**
   - After voting, navigate to "View Results"
   - See current vote tallies

## Database Schema

### Tables

1. **users** - Admin and staff accounts
2. **voters** - Registered voters
3. **candidates** - Election candidates
4. **votes** - Cast votes
5. **election_settings** - System settings
6. **audit_logs** - Activity logs

## Security Features

- Password hashing using SHA-256
- SQL injection prevention using PreparedStatement
- Session-based authentication
- Role-based access control
- One-time voting enforcement
- File upload validation
- XSS protection

## Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify MySQL is running
   - Check database credentials in DatabaseConnection.java
   - Ensure database exists

2. **ClassNotFoundException: com.mysql.cj.jdbc.Driver**
   - Add MySQL JDBC driver to WEB-INF/lib folder
   - Refresh project in Eclipse

3. **404 Error**
   - Verify Tomcat is running
   - Check project deployment
   - Ensure correct URL: http://localhost:8080/BEMS/

4. **File Upload Not Working**
   - Ensure uploads directory exists: WebContent/assets/uploads/
   - Check file permissions

5. **Session Timeout**
   - Increase session timeout in web.xml
   - Default is 30 minutes

## Development Notes

- **No Maven:** This project uses manual JAR management
- **No Spring Boot:** Pure Servlet/JSP implementation
- **MVC Pattern:** Strict separation of concerns
- **Bootstrap 5:** Clean, modern UI without gradients
- **JDBC:** Direct database access without ORM

## License

This project is created for educational purposes.

## Support

For issues or questions, please refer to the code comments or contact the development team.

---

**Barangay Election Management System v1.0**
*Empowering Democratic Participation*
