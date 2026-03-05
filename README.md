# Job Portal Java Application

A comprehensive command-line based Job Portal system built with Java and MySQL, connecting job seekers with recruiters through an intuitive interface.

## 📋 Table of Contents

- [Features](#-features)
- [Technologies Used](#-technologies-used)
- [Project Structure](#-project-structure)
- [Database Configuration](#-database-configuration)
- [Installation & Setup](#-installation--setup)
- [How to Run](#-how-to-run)
- [User Roles & Workflow](#-user-roles--workflow)
- [Database Schema](#-database-schema)
- [API Documentation](#-api-documentation)
- [Contributing](#contributing)
- [License](#license)

## ✨ Features

### For Job Seekers
- **Account Management**: Create account with email validation and OTP verification
- **Profile Creation**: Build professional profile with resume upload
- **Job Search**: Browse and filter job opportunities by position and company
- **Resume Management**: Upload and store resumes in database

### For Recruiters
- **Account Management**: Dedicated recruiter accounts with authentication
- **Job Management**: Add, update, and delete job postings
- **Application Tracking**: View job applications and candidate resumes
- **Dashboard**: Comprehensive view of all job postings

### System Features
- **Email Validation**: Regex-based email format validation
- **Mobile Verification**: 10-digit mobile number validation
- **OTP System**: Simulated OTP verification for account security
- **Database Integration**: Full MySQL integration with prepared statements
- **File Handling**: Resume upload and download functionality

## 🛠 Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 8+ | Core programming language |
| **MySQL** | 5.7+ / 8.0+ | Database management |
| **JDBC** | 8.0.x | Database connectivity |
| **XAMPP** | Latest | Local server environment |
| **File I/O** | Java Standard | Resume file handling |

## 📁 Project Structure

```
JobPortalJava/
│
├── src/
│   ├── Main.java                    # Main application entry point
│   ├── recruiter/
│   │   └── RecruiterService.java   # Recruiter-specific operations
│   ├── jobseeker/
│   │   └── JobSeekerService.java   # Job seeker operations
│   ├── resume/
│   │   └── ResumeService.java      # Resume handling logic
│   └── database/
│       └── DBConnection.java       # Database connection management
│
├── database_sql/
│   └── project_database.sql        # Complete database setup script
│
└── README.md                        # This documentation file
```

## 🗄 Database Configuration

### Prerequisites
- **XAMPP** installed on your system
- **MySQL/MariaDB** service running

### Database Setup Steps

1. **Start XAMPP**
   - Launch XAMPP Control Panel
   - Start **Apache** and **MySQL** services
   - Ensure both services show green status

2. **Import Database**
   - Open **phpMyAdmin** (http://localhost/phpmyadmin)
   - Click on **Import** tab
   - Choose `database_sql/project_database.sql` file
   - Click **Go** to import

3. **Verify Database**
   - Database name: `project`
   - Tables created: `data`, `recruterdata`, `recruter`, `forprofile`
   - Sample data included for testing

### Database Credentials
```properties
Database URL: jdbc:mysql://localhost:3306/project
Username: root
Password: (empty - default XAMPP setting)
```

## 🚀 Installation & Setup

### 1. Clone/Download the Project
```bash
# If using git
git clone <repository-url>
cd JobPortalJava

# Or download and extract the ZIP file
```

### 2. Set Up Database
Follow the [Database Configuration](#-database-configuration) steps above.

### 3. Configure Java Environment
- Ensure **Java JDK 8+** is installed
- Set JAVA_HOME environment variable
- Verify installation: `java -version`

### 4. Add MySQL Connector
Download MySQL Connector/J and add to classpath:
```bash
# Option 1: Add JAR to classpath during compilation
javac -cp ".;mysql-connector-java-8.0.xx.jar" src/*.java

# Option 2: Place JAR in lib folder and update classpath
```

## 🏃 How to Run

### Compile the Project
```bash
# Navigate to project directory
cd JobPortalJava

# Compile all Java files
javac -cp ".;mysql-connector-java-8.0.xx.jar" src/*.java src/*/*.java

# Alternative: Create a batch file for compilation
```

### Run the Application
```bash
# Run the main class
java -cp ".;mysql-connector-java-8.0.xx.jar;src" Main

# Or from the src directory
cd src
java -cp ".;../mysql-connector-java-8.0.xx.jar" Main
```

### Quick Start Commands
```bash
# One-liner compile and run (Windows)
javac -cp ".;mysql-connector-java-8.0.xx.jar" src\*.java src\*\*.java && java -cp ".;mysql-connector-java-8.0.xx.jar;src" Main

# One-liner compile and run (Linux/Mac)
javac -cp ".:mysql-connector-java-8.0.xx.jar" src/*.java src/*/*.java && java -cp ".:mysql-connector-java-8.0.xx.jar:src" Main
```

## 👥 User Roles & Workflow

### Job Seeker Workflow
1. **Create Account**
   - Enter personal details (name, email, mobile)
   - Email validation with regex pattern
   - Mobile number validation (10 digits)
   - OTP verification process
   - Set password

2. **Login**
   - Enter username and password
   - Authentication against database

3. **Create Profile**
   - Upload resume file (.txt format)
   - Enter professional information
   - Store resume in database as BLOB

4. **Search Jobs**
   - View all available job postings
   - Search by position and company
   - Apply for jobs (resume sent to recruiter)

### Recruiter Workflow
1. **Create Account**
   - Similar registration process as job seeker
   - Dedicated recruiter database table

2. **Login Dashboard**
   - View job applications
   - Manage job postings

3. **Job Management**
   - Add new job openings
   - Update existing postings
   - Delete job postings
   - View all postings in tabular format

4. **Resume Management**
   - View candidate resumes
   - Download resume files
   - Access applicant details

## 📊 Database Schema

### Tables Overview

#### `data` - Job Seeker Accounts
- `id` (INT, AUTO_INCREMENT, PRIMARY KEY)
- `name` (VARCHAR(100)) - Job seeker name
- `mail_id` (VARCHAR(100), UNIQUE) - Email address
- `mobile_no` (VARCHAR(10), UNIQUE) - Mobile number
- `pswd` (VARCHAR(255)) - Encrypted password
- `created_at` (TIMESTAMP) - Account creation time

#### `recruterdata` - Recruiter Accounts
- Similar structure to `data` table
- Stores recruiter authentication information

#### `recruter` - Job Postings
- `id` (INT, AUTO_INCREMENT, PRIMARY KEY)
- `c_name` (VARCHAR(100)) - Company name
- `post` (VARCHAR(100)) - Job position
- `salary` (DECIMAL(10,2)) - Salary amount
- `location` (VARCHAR(100)) - Job location
- `posted_by` (VARCHAR(100)) - Recruiter name
- `posted_at` (TIMESTAMP) - Posting date

#### `forprofile` - Job Seeker Profiles
- `id` (INT, AUTO_INCREMENT, PRIMARY KEY)
- `name` (VARCHAR(100)) - Profile name
- `mail_id` (VARCHAR(100), UNIQUE) - Email
- `mobile_no` (VARCHAR(10), UNIQUE) - Mobile
- `resume` (LONGBLOB) - Resume file data
- `created_at` (TIMESTAMP) - Profile creation
- `updated_at` (TIMESTAMP) - Last update

### Database Features
- **Stored Procedures**: For common database operations
- **Triggers**: For data validation
- **Views**: For optimized data access
- **Indexes**: For performance optimization
- **Constraints**: For data integrity

## 🔧 API Documentation

### Database Connection Class
```java
// Get database connection
Connection conn = DBConnection.getConnection();

// Prepare statement
PreparedStatement pst = DBConnection.prepareStatement(sql);

// Test connection
DBConnection.testConnection();

// Close connection
DBConnection.closeConnection();
```

### Recruiter Service Methods
```java
// Main menu
RecruiterService.recruiterMenu();

// Account operations
RecruiterService.createAccount();
boolean success = RecruiterService.loginAccount();

// Job management
RecruiterService.addNewOpening();
RecruiterService.update();
RecruiterService.delete();
RecruiterService.display();

// Resume operations
RecruiterService.printResume();
RecruiterService.jobApplication(position);
```

### Job Seeker Service Methods
```java
// Main menu
JobSeekerService.jobSeekerMenu();

// Account operations
JobSeekerService.signup();
boolean success = JobSeekerService.login();

// Profile and jobs
JobSeekerService.forjob();
JobSeekerService.viewJobs();
```

### Resume Service Methods
```java
// Create profile with resume
ResumeService.createProfile();
```

## 🔒 Security Features

- **Input Validation**: Email and mobile number format validation
- **SQL Injection Prevention**: Use of prepared statements
- **OTP Verification**: Simulated two-factor authentication
- **Password Storage**: Plain text (should be hashed in production)
- **File Upload**: Resume file validation and secure storage

## 🐛 Common Issues & Solutions

### Database Connection Issues
```bash
# Error: Connection refused
# Solution: Ensure MySQL is running in XAMPP

# Error: Access denied
# Solution: Check database credentials in DBConnection.java

# Error: Database not found
# Solution: Import the SQL file using phpMyAdmin
```

### Compilation Issues
```bash
# Error: Package not found
# Solution: Add MySQL connector JAR to classpath

# Error: Cannot find symbol
# Solution: Ensure all files are in correct package structure
```

### Runtime Issues
```bash
# Error: ClassNotFound
# Solution: Check MySQL connector JAR in classpath

# Error: File not found
# Solution: Ensure resume files exist before upload
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Development Guidelines
- Follow Java naming conventions
- Add proper error handling
- Document new methods
- Test database operations
- Validate user inputs

## 📝 To-Do List

- [ ] Add password hashing (BCrypt)
- [ ] Implement email notifications
- [ ] Add file type validation for resumes
- [ ] Create GUI interface
- [ ] Add job application status tracking
- [ ] Implement search filters
- [ ] Add export functionality
- [ ] Create unit tests
- [ ] Add logging framework
- [ ] Implement session management

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Job Portal Development Team**
- Java Backend Development
- Database Design
- System Architecture

## 📞 Support

For support and queries:
- Create an issue in the repository
- Check the [Issues](../../issues) section
- Review existing documentation

## 🙏 Acknowledgments

- **Oracle** - MySQL Connector/J
- **Apache** - XAMPP Server
- **Stack Overflow** - Community support
- **Java Community** - Best practices and guidelines

---

**Note**: This is a command-line application designed for educational purposes. For production use, consider implementing additional security measures, GUI interface, and advanced features.
