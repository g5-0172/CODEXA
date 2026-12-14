# CODEXA - Database and Authentication Testing

## 1. Testing Overview

**Project:** CODEXA - Think. Solve. Learn.  
**Module:** Database and Authentication  
**Tested By:** Ruchika Verma  
**Branch:** ruchika  
**Testing Date:** 14 December 2026

## 2. Testing Environment

- Programming Language: Java
- Database: MySQL
- Database Connectivity: JDBC
- IDE: Visual Studio Code
- Database Tool: MySQL Workbench
- Operating System: Windows 11

## 3. Authentication Test Cases

| Test ID | Test Case | Expected Result | Status |
|---------|-----------|-----------------|--------|
| TC01 | Valid registration | Registration successful | PASS |
| TC02 | Duplicate username with different capitalization | Registration rejected | PASS |
| TC03 | Whitespace-only password | Validation error | PASS |
| TC04 | Username exceeding 30 characters | Registration rejected | PASS |
| TC05 | Username containing exactly 30 characters | Registration successful | PASS |
| TC06 | Incorrect login password | Login rejected | PASS |
| TC07 | Correct login credentials | Login successful | PASS |
| TC08 | Password storage verification | PBKDF2 format detected | PASS |

## 4. Database Test Cases

| Test ID | Test Case | Expected Result | Status |
|---------|-----------|-----------------|--------|
| TC09 | Database connectivity | Connection successful | PASS |
| TC10 | Users table verification | All 5 required columns present | PASS |
| TC11 | Scores table verification | All 5 required columns present | PASS |
| TC12 | Score insertion | Score stored successfully | PASS |
| TC13 | Score retrieval after login | Previous score displayed | PASS |
| TC14 | Cumulative score verification | Java and MySQL totals match | PASS |

## 5. Password Storage Verification

The application uses PBKDF2 for password hashing.

| Parameter | Value |
|-----------|-------|
| Algorithm | PBKDF2WithHmacSHA256 |
| Iterations | 120000 |
| Salt Length | 16 bytes |
| Derived Key Length | 256 bits |
| Encoding | Base64 |
| Observed Stored Length | 83 characters |

### Verification Query

```sql
SELECT username,
       SUBSTRING_INDEX(password_hash, '$', 1) AS algorithm,
       LENGTH(password_hash) AS hash_length
FROM users;
```

### Observed Result

| User | Algorithm | Stored Length |
|------|-----------|---------------|
| Sasuke | PBKDF2 | 83 |
| Sakura | PBKDF2 | 83 |

## 6. Score Persistence Testing

| Description | Score |
|-------------|-------|
| Initial Score | 0 |
| First Recorded Score | 10 |
| Additional Points | 20 |
| Expected Cumulative Score | 30 |
| Java Application Score | 30 |
| MySQL Database Score | 30 |

### Verification Query

```sql
SELECT user_id, SUM(score) AS total_score
FROM scores
GROUP BY user_id;
```

The cumulative score displayed after login matched the
score stored in the database.

## 7. Database Structure Verification

### Users Table

- user_id
- name
- username
- password_hash
- created_at

### Scores Table

- score_id
- user_id
- score
- difficulty
- played_at

All ten required columns were successfully verified using
DBTest.java.

## 8. Database Statistics

| Description | Observed Value |
|-------------|----------------|
| Registered Users | 2 |
| Score Records | 2 |
| Required Tables Verified | 2 |
| Required Columns Verified | 10 |

## 9. Additional Tests Pending

- Name exceeding 100 characters.
- Negative score validation.
- Invalid difficulty validation.
- Missing table and column detection.
- Database connection failure handling.

## 10. Conclusion

All 14 documented test cases passed successfully.

Registration, login, password storage format, database
connectivity, score insertion, score retrieval and
cumulative score calculation were verified through
manual testing using the Java application and MySQL
Workbench.