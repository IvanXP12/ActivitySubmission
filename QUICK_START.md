# Quick Start Guide - BEMS

## Prerequisites Checklist

- [ ] JDK 8+ installed
- [ ] Eclipse IDE for Java EE installed
- [ ] Apache Tomcat 8.5 downloaded and extracted
- [ ] MySQL Server 8.0 installed and running
- [ ] MySQL JDBC Driver (mysql-connector-java-8.x.x.jar) downloaded

## 5-Minute Setup

### 1. Database Setup (2 minutes)

```bash
# Login to MySQL
mysql -u root -p

# Execute the database script
source /path/to/database.sql

# Or copy-paste the entire database.sql content
```

### 2. Eclipse Project Setup (2 minutes)

1. Open Eclipse
2. File → New → Dynamic Web Project
   - Name: `BEMS`
   - Target Runtime: Apache Tomcat v8.5
   - Dynamic Web Module: 3.1
3. Copy project files:
   - Copy `src/` → Eclipse project `src/`
   - Copy `WebContent/` → Eclipse project `WebContent/`
4. Add MySQL JDBC Driver:
   - Copy `mysql-connector-java-8.x.x.jar` to `WebContent/WEB-INF/lib/`

### 3. Configure Database Connection (30 seconds)

Edit `src/com/bems/util/DatabaseConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/barangay_election?useSSL=false&serverTimezone=UTC";
private static final String USERNAME = "root";
private static final String PASSWORD = "your_mysql_password";
```

### 4. Run the Application (30 seconds)

1. Right-click project → Run As → Run on Server
2. Select Tomcat v8.5
3. Click Finish
4. Browser opens automatically to: `http://localhost:8080/BEMS/`

## First Login

### Admin Login
- URL: `http://localhost:8080/BEMS/admin/login`
- Username: `admin`
- Password: `admin123`

### Test the System

1. **Add Candidates**
   - Login as admin
   - Go to Candidates → Add Candidate
   - Fill details and submit

2. **Register as Voter**
   - Go to home page
   - Click "Register"
   - Fill registration form
   - Upload ID proof

3. **Approve Voter**
   - Login as admin
   - Go to Voter Verification
   - Click "Approve" for pending voter

4. **Open Voting**
   - Admin Dashboard → Click "Open Voting"

5. **Cast Vote**
   - Logout from admin
   - Login as voter
   - Go to "Cast Vote"
   - Select candidates and submit

6. **View Results**
   - Admin or Voter → View Results

## Troubleshooting

### Issue: Database connection failed
**Solution:** 
- Check MySQL is running: `mysql -u root -p`
- Verify credentials in DatabaseConnection.java

### Issue: ClassNotFoundException
**Solution:** 
- Ensure mysql-connector-java-8.x.x.jar is in WEB-INF/lib/
- Refresh Eclipse project (F5)

### Issue: 404 Not Found
**Solution:** 
- Verify Tomcat is running
- Check project is deployed
- URL should be: http://localhost:8080/BEMS/

### Issue: File upload not working
**Solution:** 
- Create directory: WebContent/assets/uploads/
- Check folder permissions

## Project Structure Overview

```
BEMS/
├── src/com/bems/
│   ├── dao/          # Database access layer
│   ├── model/        # Data models
│   ├── servlet/      # Controllers
│   └── util/         # Utilities
├── WebContent/
│   ├── WEB-INF/
│   │   ├── views/    # JSP pages
│   │   └── web.xml   # Configuration
│   ├── assets/       # Static files
│   └── *.jsp         # Public pages
└── database.sql      # Database schema
```

## Key Features to Test

1. ✅ Admin login and dashboard
2. ✅ Candidate management (CRUD)
3. ✅ Voter registration
4. ✅ Voter verification (approve/deny)
5. ✅ Election control (open/close)
6. ✅ Ballot system with validation
7. ✅ Vote casting (one-time only)
8. ✅ Results viewing
9. ✅ User management
10. ✅ Audit logs

## Default Data

The database comes pre-loaded with:
- 1 Admin user (admin/admin123)
- 12 Sample candidates
- Election settings (voting closed by default)

## Next Steps

1. Customize candidate positions if needed
2. Add more admin/staff users
3. Configure email notifications (optional)
4. Customize UI colors and branding
5. Add more validation rules

## Support

For detailed documentation, see README.md

---

**Ready to run in Eclipse + Tomcat without any modifications!**
