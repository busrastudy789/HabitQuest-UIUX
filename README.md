# 🎯 HabitQuest - Habit Tracker Application

A full-featured Java desktop application that combines secure user authentication with an interactive habit tracking system. Build better habits, earn points, and maintain streaks!

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Requirements](#requirements)
- [Installation](#installation)
- [Setup Instructions](#setup-instructions)
- [Quick Start](#quick-start)
- [Usage Guide](#usage-guide)
- [Project Structure](#project-structure)
- [Architecture](#architecture)
- [Technologies](#technologies)
- [Troubleshooting](#troubleshooting)
- [Security](#security)
- [Future Enhancements](#future-enhancements)

---

## 🚀 Overview

HabitQuest is a desktop application built with Java Swing that helps users build and track their daily habits. The application features:

- **Secure Authentication**: User registration and login with password hashing
- **Database Integration**: All user data persisted in MySQL database
- **Habit Tracking**: Create, monitor, and delete habits with time-based scheduling
- **Gamification**: Earn points for completed habits and bonus rewards for streaks
- **User-Friendly Interface**: Beautiful GUI designed with Java Swing

The application is perfect for:
- Building morning/evening routines
- Tracking fitness habits
- Maintaining productive work schedules
- Monitoring study sessions
- Managing wellness routines

---

## ✨ Features

### Authentication System
✅ User registration with email validation
✅ Secure login with SHA-256 password hashing
✅ Unique salt per user for enhanced security
✅ Duplicate username/email detection
✅ Password strength requirements (min 6 chars, uppercase, lowercase, digit)
✅ Prepared statements to prevent SQL injection

### Habit Tracking
✅ Create habits with custom time windows (HHMM format)
✅ Check-in habits within allowed time ranges
✅ Real-time streak counter
✅ Points system (+10 for completion, -5 for failure)
✅ 7-day streak bonuses (+10 bonus points)
✅ View habit details and statistics
✅ Delete habits from tracker
✅ Total points and habits counter

### User Interface
✅ Professional Swing GUI components
✅ Dialog boxes for forms
✅ Real-time list updates
✅ Color-coded buttons and messages
✅ Responsive error handling
✅ Session management with logout

### Database
✅ MySQL integration
✅ Automatic table creation on startup
✅ Connection pooling ready
✅ Prepared statements for security

---

## 📦 Requirements

### System Requirements
- **Operating System**: Windows, macOS, or Linux
- **Java**: JDK 8 or higher
- **RAM**: Minimum 512 MB
- **Storage**: 200 MB

### Software Prerequisites
- **Java Development Kit (JDK)**: [Download here](https://www.oracle.com/java/technologies/downloads/)
- **XAMPP**: [Download here](https://www.apachefriends.org/download.html)
  - Includes MySQL, Apache, and phpMyAdmin
  - Version 7.0+ recommended
- **MySQL Connector JAR**: [Download here](https://dev.mysql.com/downloads/connector/j/)
  - mysql-connector-java-8.0.33.jar (or latest version)

### Verify Java Installation
```bash
java -version
javac -version
```

Both should return version 8 or higher.

---

## 💾 Installation

### Step 1: Download XAMPP

1. Visit: https://www.apachefriends.org/download.html
2. Download version for your OS (Windows/Mac/Linux)
3. Run the installer with default settings
4. Installation location:
   - Windows: `C:\xampp`
   - Mac: `/Applications/XAMPP`
   - Linux: `/opt/lampp`

### Step 2: Start MySQL

**Windows:**
1. Open XAMPP Control Panel
2. Find "MySQL" in the list
3. Click "Start" button
4. Wait for "Running" status in green

**Mac/Linux:**
```bash
# Mac
sudo /Applications/XAMPP/xamppfiles/xampp start

# Linux
sudo /opt/lampp/xampp start
```

### Step 3: Download MySQL Connector JAR

**Easiest Method:**
1. Go to: https://mvnrepository.com/artifact/mysql/mysql-connector-java
2. Click latest version
3. Click "JAR" download link
4. Save as `mysql-connector-java-8.0.33.jar`

**Alternative:**
- Direct link: https://repo1.maven.org/maven2/mysql/mysql-connector-java/8.0.33/mysql-connector-java-8.0.33.jar
- Just click and download!

### Step 4: Get Project Files

All Java files are provided:
- `LoginUI.java`
- `RegistrationUI.java`
- `HabitUI.java`
- `Habit.java`
- `DatabaseConnection.java`
- `UserDAO.java`
- `PasswordUtil.java`
- `User.java`

Create a project folder and place all files there.

---

## 🔧 Setup Instructions

### Step 1: Create Database

1. Open browser and go to: http://localhost/phpmyadmin
2. Click "New" in left sidebar
3. Enter database name: `login_app`
4. Click "Create"
5. Select the `login_app` database
6. Go to "SQL" tab
7. Paste and run this SQL:

```sql
CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) UNIQUE NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  password_hash VARCHAR(255) NOT NULL,
  salt VARCHAR(255) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

8. Click "Go" button
9. You should see: "1 row(s) affected" ✓

### Step 2: Place MySQL JAR

1. Copy `mysql-connector-java-8.0.33.jar` to your project folder
2. Your project structure should look like:

```
HabitQuestApp/
├── LoginUI.java
├── RegistrationUI.java
├── HabitUI.java
├── Habit.java
├── DatabaseConnection.java
├── UserDAO.java
├── PasswordUtil.java
├── User.java
├── mysql-connector-java-8.0.33.jar
├── compile_and_run.bat
└── compile_and_run.sh
```

### Step 3: Verify Database Connection

1. In phpMyAdmin, you should see:
   - Database: `login_app` in left panel
   - Table: `users` under the database
   - Columns: user_id, username, email, password_hash, salt, created_at

If not, re-run the SQL command above.

---

## 🚀 Quick Start

### Windows

```powershell
# Navigate to project folder
cd C:\path\to\HabitQuestApp

# Option A: Use batch script (easiest)
.\compile_and_run.bat

# Option B: Manual compile and run
javac -cp mysql-connector-java-8.0.33.jar *.java
java -cp .;mysql-connector-java-8.0.33.jar LoginUI
```

### Mac/Linux

```bash
# Navigate to project folder
cd /path/to/HabitQuestApp

# Option A: Use shell script (easiest)
chmod +x compile_and_run.sh
./compile_and_run.sh

# Option B: Manual compile and run
javac -cp mysql-connector-java-8.0.33.jar *.java
java -cp .:mysql-connector-java-8.0.33.jar LoginUI
```

### Expected Output

You should see:
1. Compilation output (if .class files not present)
2. HabitQuest login window opens
3. "🎯 HabitQuest - Build Your Best Habits" display

---

## 📖 Usage Guide

### First-Time Setup

#### Register a New Account

1. Launch the application
2. Click "📝 Register" button
3. Fill in the form:
   - **Username**: Create a unique username (3+ characters)
   - **Email**: Enter valid email (example@test.com)
   - **Password**: Must have:
     - Minimum 6 characters
     - 1 uppercase letter (A-Z)
     - 1 lowercase letter (a-z)
     - 1 digit (0-9)
   - **Confirm Password**: Re-enter same password
4. Click "Register" button
5. See "Account created! Please login." message
6. Click "Login" on next screen

**Example Registration:**
```
Username: john_doe
Email: john@example.com
Password: MyHabit123
```

#### Login to Account

1. Enter username and password
2. Click "🔓 Login" button
3. HabitUI (main app) opens with your username at top
4. You're now in the habit tracker!

### Using the Habit Tracker

#### Add a Habit

1. Click "➕ Add Habit" button
2. Fill in the form:
   - **Habit Name**: What you want to track (e.g., "Morning Run")
   - **Start Time**: When habit period begins (HHMM format)
   - **End Time**: When habit period ends (HHMM format)
3. Click "Save"
4. Habit appears in your list

**Example Habit:**
```
Name: Morning Exercise
Start: 0600 (6:00 AM)
End: 0700 (7:00 AM)
```

**Time Format Guide:**
```
0600 = 6:00 AM
1200 = 12:00 PM (Noon)
1430 = 2:30 PM
2100 = 9:00 PM
2359 = 11:59 PM
```

#### Check-in a Habit

1. Select a habit from the list (click to highlight)
2. Click "✓ Check-in" button
3. A dialog appears asking:
   - **Current Time** (HHMM format)
   - **Completed?** (Yes or No)
4. Enter current time and select status
5. Click "Submit"

**Results:**
- ✅ **Completed**: +10 points, streak increases by 1
- ❌ **Not Completed**: -5 points, streak resets to 0
- 🎁 **Every 7-day Streak**: Bonus +10 points!

Example:
```
Habit: Morning Exercise
Time Range: 0600-0700
Current Time: 0630
Completed: Yes
Result: +10 points, Streak: 1
```

#### View Habit Details

1. Select a habit from the list
2. Click "👁 View Details" button
3. See:
   - Habit name
   - Time range
   - Current streak (consecutive days)
   - Total points earned

#### Delete a Habit

1. Select a habit from the list
2. Click "🗑 Delete" button
3. Confirm deletion
4. Habit is removed

#### Track Progress

- **Total Habits Counter**: Shows how many habits you're tracking
- **Total Points Counter**: Shows combined points from all habits
- Updates in real-time as you check-in

#### Logout

1. Click "🚪 Logout" button
2. Confirm you want to logout
3. Returns to login screen
4. All data saved to database

---

## 📁 Project Structure

### Files Overview

```
HabitQuestApp/
│
├── Java Source Files (8 files)
│   ├── LoginUI.java                 # Login screen interface
│   ├── RegistrationUI.java          # Registration form
│   ├── HabitUI.java                 # Main application window
│   ├── Habit.java                   # Habit data model
│   ├── DatabaseConnection.java      # MySQL connection handler
│   ├── UserDAO.java                 # Database operations
│   ├── User.java                    # User data model
│   └── PasswordUtil.java            # Password hashing utilities
│
├── Build Scripts
│   ├── compile_and_run.bat          # Windows launcher
│   └── compile_and_run.sh           # Mac/Linux launcher
│
├── Generated Files (after compilation)
│   ├── LoginUI.class
│   ├── RegistrationUI.class
│   ├── HabitUI.class
│   ├── Habit.class
│   ├── DatabaseConnection.class
│   ├── UserDAO.class
│   ├── User.class
│   └── PasswordUtil.class
│
├── Libraries
│   └── mysql-connector-java-8.0.33.jar
│
└── Documentation
    ├── README.md                    # This file
    ├── HABITQUEST_GUIDE.txt         # Complete setup guide
    └── ARCHITECTURE.txt             # System design details
```

### File Descriptions

| File | Lines | Purpose |
|------|-------|---------|
| LoginUI.java | 120 | Login window with authentication |
| RegistrationUI.java | 160 | Registration form with validation |
| HabitUI.java | 400+ | Main application interface |
| Habit.java | 80 | Habit data model and methods |
| DatabaseConnection.java | 30 | MySQL connection management |
| UserDAO.java | 140 | Database CRUD operations |
| PasswordUtil.java | 90 | Password hashing and validation |
| User.java | 60 | User data model |

**Total Lines of Code: ~1,080 lines**

---

## 🏗️ Architecture

### System Layers

```
┌─────────────────────────────────────────┐
│       PRESENTATION LAYER (GUI)          │
│  LoginUI → RegistrationUI → HabitUI    │
└────────────────────┬────────────────────┘
                     ↓
┌─────────────────────────────────────────┐
│      BUSINESS LOGIC LAYER               │
│  Habit, PasswordUtil, User              │
└────────────────────┬────────────────────┘
                     ↓
┌─────────────────────────────────────────┐
│      DATA ACCESS LAYER (DAO)            │
│  UserDAO, DatabaseConnection            │
└────────────────────┬────────────────────┘
                     ↓
┌─────────────────────────────────────────┐
│      DATABASE LAYER                     │
│  MySQL (users table)                    │
└─────────────────────────────────────────┘
```

### Application Flow

```
START
  ↓
LoginUI Opens
  ├─→ Register Path
  │     ├─→ RegistrationUI Opens
  │     ├─→ Validate Input
  │     ├─→ Hash Password
  │     ├─→ Save to Database
  │     └─→ Back to Login
  │
  └─→ Login Path
        ├─→ Query Database
        ├─→ Verify Password Hash
        ├─→ HabitUI Opens
        └─→ User Sees Their Habits
```

---

## 🛠️ Technologies

### Languages
- **Java 8+** - Primary language
- **SQL** - Database queries
- **Bash/Batch** - Build scripts

### Frameworks & Libraries
- **Swing** - GUI components
- **MySQL** - Database
- **JDBC** - Database connectivity
- **SHA-256** - Password hashing

### Tools
- **JDK** (Java Development Kit)
- **XAMPP** (Local server with MySQL)
- **phpMyAdmin** (Database management)

### Versions
- Java: 8 or higher
- MySQL: 5.7+
- MySQL Connector: 8.0.33+

---

## 🔧 Troubleshooting

### Common Issues & Solutions

#### Error: "MySQL connector JAR file not found!"

**Problem**: Application can't find the JAR file

**Solutions**:
1. Download JAR from: https://dev.mysql.com/downloads/connector/j/
2. Or faster: https://mvnrepository.com/artifact/mysql/mysql-connector-java
3. Place in project folder with other Java files
4. Verify file exists:
   ```powershell
   dir mysql-connector*.jar
   ```
5. Verify filename format: `mysql-connector-java-8.0.33.jar`

#### Error: "Can't connect to MySQL server"

**Problem**: Database connection failed

**Solutions**:
1. Start MySQL in XAMPP Control Panel
2. Verify XAMPP is installed correctly
3. Test connection in phpMyAdmin (http://localhost/phpmyadmin)
4. Check DatabaseConnection.java settings:
   - URL: jdbc:mysql://localhost:3306/login_app
   - User: root
   - Password: (empty by default)

#### Error: "Main method not found in class Habit"

**Problem**: Trying to run wrong class

**Solutions**:
1. Always run: `java -cp .;mysql-connector-java-8.0.33.jar LoginUI`
2. Never run Habit.java directly
3. Habit is a data model, not an executable class

#### Error: "Unknown database 'login_app'"

**Problem**: Database wasn't created

**Solutions**:
1. Go to http://localhost/phpmyadmin
2. Click "New" and create database "login_app"
3. Run the SQL command from Setup Instructions above
4. Verify table "users" exists

#### Error: "Access denied for user 'root'@'localhost'"

**Problem**: Wrong database credentials

**Solutions**:
1. XAMPP default has no password (empty string)
2. Check DatabaseConnection.java line 4:
   ```java
   private static final String PASSWORD = "";
   ```
3. If you set a password in XAMPP, update this line:
   ```java
   private static final String PASSWORD = "your_password";
   ```
4. Recompile: `javac -cp mysql-connector-java-8.0.33.jar *.java`

#### Error: "Invalid username or password" during login

**Problem**: Credentials don't match

**Solutions**:
1. Make sure you registered first
2. Check username is exact (case-sensitive)
3. Verify password was entered correctly
4. Try registering a new test account
5. Check database in phpMyAdmin:
   - Go to login_app → users table
   - See if your user is listed

#### Window doesn't open / Application hangs

**Problem**: Slow startup or display issue

**Solutions**:
1. Wait 5-10 seconds (first load is slower)
2. Check console for error messages
3. Verify Java installation: `java -version`
4. Try restarting MySQL
5. Close and recompile

### Getting Help

1. **Check Compilation Output**: Look for specific error messages
2. **Verify File Structure**: Ensure all files in same folder
3. **Test Database**: Use phpMyAdmin to check MySQL
4. **Read Error Messages**: They usually indicate the problem
5. **Recompile Everything**: Delete .class files and recompile

---

## 🔐 Security

### Implemented Security Features

✅ **Password Hashing**
- SHA-256 algorithm with unique salt per user
- Passwords never stored in plaintext
- Salt randomly generated using SecureRandom

✅ **Database Protection**
- Prepared statements (prevents SQL injection)
- Input validation on all fields
- Error handling without exposing database details

✅ **Authentication**
- Password strength requirements enforced
- Email format validation
- Duplicate username/email detection
- Secure login verification

✅ **Session Management**
- Logout functionality
- Data stored per user
- Credentials not persisted in memory

### Security Best Practices

1. **Use Strong Passwords**
   - Minimum 6 characters
   - Mix of uppercase, lowercase, digits
   - Don't use common words

2. **Keep Database Secure**
   - Don't expose login_app database online
   - Use HTTPS in production
   - Restrict database access

3. **Update Libraries**
   - Keep MySQL Connector up to date
   - Update Java when new versions release

### Production Deployment Notes

⚠️ **This application is for learning/development use only.**

For production deployment, add:
- BCrypt or Argon2 password hashing (better than SHA-256)
- HTTPS/SSL encryption for network traffic
- Rate limiting on login attempts
- Account lockout after failed attempts
- Password reset functionality
- Email verification system
- Two-factor authentication
- Proper session tokens (JWT)
- Database connection pooling
- Comprehensive logging and monitoring
- Regular security audits

---

## 🚀 Future Enhancements

### Planned Features

1. **Database Persistence for Habits**
   - Save habits to database
   - Persist streak/points data
   - View historical data

2. **Advanced Statistics**
   - Charts and graphs
   - Progress visualization
   - Weekly/monthly reports
   - Habit completion rate

3. **Social Features**
   - Share progress with friends
   - Leaderboards
   - Community challenges
   - Social login

4. **Notifications**
   - Habit reminders
   - Desktop notifications
   - Sound alerts
   - Email notifications

5. **Habit Categories**
   - Organize habits by type
   - Filter by category
   - Category-specific goals

6. **Advanced Gamification**
   - Badges and achievements
   - Level system
   - Rewards shop
   - Daily challenges

7. **Mobile App**
   - Android/iOS version
   - Cloud synchronization
   - Offline mode

8. **UI/UX Improvements**
   - Dark mode theme
   - Customizable colors
   - Responsive layout
   - Better animations

9. **Data Management**
   - Export to CSV/PDF
   - Import/backup functionality
   - Data analytics
   - API endpoints

10. **Multi-user**
    - Admin panel
    - User management
    - Role-based access
    - Activity logging

---

## 📝 Testing Scenarios

### Before Deployment

Test these scenarios:

1. **Registration**
   - ✅ Valid registration succeeds
   - ✅ Duplicate username rejected
   - ✅ Duplicate email rejected
   - ✅ Weak password rejected
   - ✅ Invalid email rejected
   - ✅ Empty fields rejected

2. **Login**
   - ✅ Valid credentials work
   - ✅ Wrong password fails
   - ✅ Non-existent user fails
   - ✅ Empty fields fail

3. **Habits**
   - ✅ Add habit appears in list
   - ✅ Check-in within time adds points
   - ✅ Check-in outside time rejected
   - ✅ Failed check-in reduces points
   - ✅ 7-day streak gives bonus
   - ✅ Delete habit removes it

4. **Database**
   - ✅ Data persists after logout/login
   - ✅ Multiple users have separate data
   - ✅ Users can't see other users' data

---

## 📞 Support

### Resources

- **Official Java Docs**: https://docs.oracle.com/javase/
- **XAMPP Documentation**: https://www.apachefriends.org/
- **MySQL Documentation**: https://dev.mysql.com/doc/
- **Swing Tutorial**: https://docs.oracle.com/javase/tutorial/uiswing/

### Files Provided

- `HABITQUEST_GUIDE.txt` - Detailed setup guide
- `ARCHITECTURE.txt` - System design details
- This README.md - Complete documentation

---

## 📄 License & Credits

This is an educational project demonstrating:
- Java GUI development (Swing)
- Database integration (MySQL/JDBC)
- Security best practices (password hashing)
- Object-oriented programming
- MVC architectural pattern

Feel free to use, modify, and distribute for learning purposes.

---

## 🎓 Learning Outcomes

By studying and using this project, you'll learn:

✅ **Java Fundamentals**
- OOP principles (classes, inheritance, encapsulation)
- Exception handling
- Collections (ArrayList, HashMap)
- File I/O

✅ **GUI Development**
- Swing components
- Layout managers (GridBagLayout, BorderLayout)
- Event handling
- Dialog boxes

✅ **Database Programming**
- JDBC connectivity
- Prepared statements
- SQL operations (CRUD)
- Connection management

✅ **Security**
- Password hashing
- Input validation
- SQL injection prevention
- Secure authentication

✅ **Software Design**
- MVC pattern
- DAO pattern
- Layered architecture
- Code organization

---

## ✨ Getting Started Now!

1. **Setup Database**: Follow "Setup Instructions" section
2. **Download JAR**: Get mysql-connector-java JAR file
3. **Place Files**: Copy all .java files to project folder
4. **Compile**: Run `compile_and_run.bat` or `compile_and_run.sh`
5. **Register**: Create test account
6. **Enjoy**: Start tracking your habits!

---

## 🎯 Quick Commands Reference

```bash
# Compile all files
javac -cp mysql-connector-java-8.0.33.jar *.java

# Run application
java -cp .;mysql-connector-java-8.0.33.jar LoginUI  # Windows
java -cp .:mysql-connector-java-8.0.33.jar LoginUI  # Mac/Linux

# Clean compiled files
del *.class                    # Windows
rm *.class                     # Mac/Linux

# Check Java version
java -version

# Verify JAR exists
dir mysql-connector*.jar       # Windows
ls mysql-connector*.jar        # Mac/Linux
```

---

**Happy Habit Building! 🚀 Build your best self, one habit at a time! 💪**

---

*Last Updated: 2026*
*Version: 1.0*
*Java: 8+*
*MySQL: 5.7+*
