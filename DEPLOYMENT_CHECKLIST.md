# Deployment Checklist - BEMS

## Pre-Deployment Requirements

### Software Installation
- [ ] JDK 8 or higher installed
- [ ] Eclipse IDE for Java EE installed
- [ ] Apache Tomcat 8.5 downloaded and extracted
- [ ] MySQL Server 8.0 installed and running
- [ ] MySQL JDBC Driver (mysql-connector-java-8.x.x.jar) downloaded

## Step-by-Step Deployment

### Phase 1: Database Setup (5 minutes)

1. **Start MySQL Server**
   - [ ] MySQL service is running
   - [ ] Can connect via MySQL client

2. **Create Database**
   ```bash
   mysql -u root -p
   source /path/to/database.sql
   ```
   - [ ] Database `barangay_election` created
   - [ ] All 6 tables created
   - [ ] Default admin user inserted
   - [ ] 12 sample candidates inserted
   - [ ] Election settings configured

3. **Verify Database**
   ```sql
   USE barangay_election;
   SHOW TABLES;
   SELECT * FROM users;
   SELECT * FROM candidates;
   ```
   - [ ] 6 tables visible
   - [ ] Admin user exists
   - [ ] Sample candidates exist

### Phase 2: Eclipse Project Setup (10 minutes)

1. **Configure Tomcat in Eclipse**
   - [ ] Window → Preferences → Server → Runtime Environments
   - [ ] Add Apache Tomcat v8.5
   - [ ] Point to Tomcat installation directory
   - [ ] Click Finish

2. **Create Dynamic Web Project**
   - [ ] File → New → Dynamic Web Project
   - [ ] Name: BEMS
   - [ ] Target Runtime: Apache Tomcat v8.5
   - [ ] Dynamic Web Module: 3.1
   - [ ] Click Finish

3. **Copy Project Files**
   - [ ] Copy `src/` folder to Eclipse project `src/`
   - [ ] Copy `WebContent/` folder to Eclipse project `WebContent/`
   - [ ] Verify all files are copied

4. **Add MySQL JDBC Driver**
   - [ ] Create `WebContent/WEB-INF/lib/` folder if not exists
   - [ ] Copy `mysql-connector-java-8.x.x.jar` to `lib/` folder
   - [ ] Right-click project → Refresh (F5)

5. **Configure Database Connection**
   - [ ] Open `src/com/bems/util/DatabaseConnection.java`
   - [ ] Update database URL if needed
   - [ ] Update username if needed (default: root)
   - [ ] Update password if needed (default: root)
   - [ ] Save file

### Phase 3: Build and Deploy (5 minutes)

1. **Clean and Build**
   - [ ] Right-click project → Clean
   - [ ] Project → Build Automatically (ensure checked)
   - [ ] Verify no compilation errors in Problems view

2. **Configure Server**
   - [ ] Window → Show View → Servers
   - [ ] Right-click in Servers view → New → Server
   - [ ] Select Tomcat v8.5 Server
   - [ ] Add BEMS project to configured
   - [ ] Click Finish

3. **Deploy and Run**
   - [ ] Right-click project → Run As → Run on Server
   - [ ] Select Tomcat v8.5 Server
   - [ ] Click Finish
   - [ ] Wait for server to start

4. **Verify Deployment**
   - [ ] Console shows "Server startup in X ms"
   - [ ] No errors in console
   - [ ] Browser opens automatically

### Phase 4: Application Testing (10 minutes)

1. **Access Home Page**
   - [ ] URL: http://localhost:8080/BEMS/
   - [ ] Home page loads successfully
   - [ ] Three buttons visible: Admin/Staff, Voter, Register

2. **Test Admin Login**
   - [ ] Click "Admin/Staff Login"
   - [ ] Username: admin
   - [ ] Password: admin123
   - [ ] Click Login
   - [ ] Dashboard loads successfully
   - [ ] Statistics display correctly

3. **Test Dashboard Features**
   - [ ] Total Voters shows 0
   - [ ] Total Candidates shows 12
   - [ ] Total Votes Cast shows 0
   - [ ] Voting Status shows CLOSED
   - [ ] Open Voting button is enabled
   - [ ] Close Voting button is disabled

4. **Test Candidate Management**
   - [ ] Navigate to Candidates
   - [ ] 12 sample candidates visible
   - [ ] Click "Add Candidate"
   - [ ] Fill form and submit
   - [ ] New candidate appears in list
   - [ ] Click Edit on a candidate
   - [ ] Update information
   - [ ] Changes saved successfully

5. **Test Voter Registration**
   - [ ] Logout from admin
   - [ ] Go to home page
   - [ ] Click "Register"
   - [ ] Fill registration form
   - [ ] Upload ID proof image
   - [ ] Submit registration
   - [ ] Success message appears

6. **Test Voter Verification**
   - [ ] Login as admin
   - [ ] Navigate to Voter Verification
   - [ ] Pending tab shows new voter
   - [ ] Click "View" to see details
   - [ ] ID proof image displays
   - [ ] Click "Approve"
   - [ ] Voter moves to Approved tab

7. **Test Voting Process**
   - [ ] Login as admin
   - [ ] Go to Dashboard
   - [ ] Click "Open Voting"
   - [ ] Status changes to OPEN
   - [ ] Logout from admin
   - [ ] Login as approved voter
   - [ ] Navigate to "Cast Vote"
   - [ ] Select 1 Punong Barangay
   - [ ] Select 3-5 Kagawad
   - [ ] Select 1 SK Chairperson
   - [ ] Click Submit Vote
   - [ ] Confirmation dialog appears
   - [ ] Confirm submission
   - [ ] Success message appears
   - [ ] Redirected to results page

8. **Test Results Viewing**
   - [ ] Results page loads
   - [ ] Vote counts display correctly
   - [ ] Candidate information visible
   - [ ] Photos display correctly

9. **Test Duplicate Vote Prevention**
   - [ ] Navigate to "Cast Vote" again
   - [ ] Error message appears
   - [ ] Voting page is blocked

10. **Test Admin Results**
    - [ ] Logout from voter
    - [ ] Login as admin
    - [ ] Navigate to Election Results
    - [ ] All results display correctly
    - [ ] Vote counts match voter results
    - [ ] Print button works

11. **Test User Management**
    - [ ] Navigate to User Management
    - [ ] Click "Add User"
    - [ ] Create new staff user
    - [ ] User appears in list
    - [ ] Click "Reset Password"
    - [ ] Password reset successful

12. **Test Audit Logs**
    - [ ] Navigate to Audit Logs
    - [ ] All activities logged
    - [ ] Login events visible
    - [ ] Voting events visible
    - [ ] Candidate changes visible
    - [ ] Timestamps correct

### Phase 5: Security Testing (5 minutes)

1. **Test Authentication**
   - [ ] Logout from admin
   - [ ] Try accessing admin pages directly
   - [ ] Redirected to login page
   - [ ] Try wrong password
   - [ ] Error message appears

2. **Test Authorization**
   - [ ] Login as voter
   - [ ] Try accessing admin URLs
   - [ ] Access denied or redirected

3. **Test Session Management**
   - [ ] Login as admin
   - [ ] Wait for session timeout (30 min) or restart server
   - [ ] Try accessing admin page
   - [ ] Redirected to login

4. **Test Password Security**
   - [ ] Check database users table
   - [ ] Passwords are hashed (not plain text)
   - [ ] Hash length is 64 characters (SHA-256)

### Phase 6: Final Verification (5 minutes)

1. **Check All Pages Load**
   - [ ] Home page
   - [ ] Admin login
   - [ ] Voter login
   - [ ] Registration page
   - [ ] Admin dashboard
   - [ ] Candidates page
   - [ ] Voter verification page
   - [ ] Voter management page
   - [ ] User management page
   - [ ] Election results (admin)
   - [ ] Audit logs
   - [ ] Voter dashboard
   - [ ] Ballot page
   - [ ] Results page (voter)

2. **Check All Features Work**
   - [ ] Login/Logout
   - [ ] Voter registration
   - [ ] Voter verification
   - [ ] Candidate CRUD
   - [ ] User CRUD
   - [ ] Election control
   - [ ] Voting
   - [ ] Results viewing
   - [ ] Audit logging

3. **Check File Uploads**
   - [ ] Voter ID proof uploads
   - [ ] Candidate photo uploads
   - [ ] Files saved in uploads directory
   - [ ] Files display correctly

4. **Check Database**
   - [ ] All tables have data
   - [ ] Votes recorded correctly
   - [ ] Audit logs populated
   - [ ] No errors in MySQL logs

## Post-Deployment Configuration

### Optional Customization

1. **Change Admin Password**
   - [ ] Login as admin
   - [ ] Go to User Management
   - [ ] Reset admin password
   - [ ] Logout and test new password

2. **Add More Candidates**
   - [ ] Navigate to Candidates
   - [ ] Add real candidates
   - [ ] Upload real photos
   - [ ] Delete sample candidates if needed

3. **Configure Election Settings**
   - [ ] Set election name
   - [ ] Configure voting hours (if needed)
   - [ ] Set up email notifications (if implemented)

4. **Customize UI**
   - [ ] Update colors in CSS
   - [ ] Change logo/branding
   - [ ] Modify text content

### Production Deployment

1. **Server Configuration**
   - [ ] Use production database server
   - [ ] Update database connection settings
   - [ ] Configure SSL/HTTPS
   - [ ] Set up firewall rules
   - [ ] Configure backup schedule

2. **Security Hardening**
   - [ ] Change default admin password
   - [ ] Remove sample data
   - [ ] Enable HTTPS only
   - [ ] Configure session timeout
   - [ ] Set up intrusion detection

3. **Performance Optimization**
   - [ ] Configure connection pooling
   - [ ] Enable caching
   - [ ] Optimize database queries
   - [ ] Set up load balancing (if needed)

4. **Monitoring**
   - [ ] Set up application monitoring
   - [ ] Configure error logging
   - [ ] Set up database monitoring
   - [ ] Configure alerts

## Troubleshooting

### Common Issues and Solutions

**Issue: Database connection failed**
- [ ] Check MySQL is running
- [ ] Verify database credentials
- [ ] Check database exists
- [ ] Verify JDBC driver in lib folder

**Issue: 404 Not Found**
- [ ] Verify Tomcat is running
- [ ] Check project is deployed
- [ ] Verify URL is correct
- [ ] Check servlet mappings

**Issue: ClassNotFoundException**
- [ ] Verify JDBC driver in WEB-INF/lib
- [ ] Refresh Eclipse project
- [ ] Clean and rebuild project

**Issue: File upload not working**
- [ ] Create uploads directory
- [ ] Check folder permissions
- [ ] Verify file size limits
- [ ] Check multipart configuration

**Issue: Session timeout too short**
- [ ] Update web.xml session-timeout
- [ ] Restart server
- [ ] Clear browser cache

## Deployment Sign-Off

### Deployment Team
- [ ] Developer: _______________
- [ ] Tester: _______________
- [ ] Admin: _______________

### Deployment Date
- [ ] Date: _______________
- [ ] Time: _______________

### Deployment Status
- [ ] Development: COMPLETE
- [ ] Testing: PASSED
- [ ] Deployment: SUCCESS
- [ ] Production: READY

### Final Approval
- [ ] Project Manager: _______________
- [ ] Technical Lead: _______________
- [ ] Client: _______________

---

**DEPLOYMENT COMPLETE ✅**

**System is now ready for production use!**
