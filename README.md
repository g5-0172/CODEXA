# CODEXA — THINK. SOLVE. LEARN.

CODEXA is a console-based Java programming quiz application designed to help students practise and improve their programming knowledge through interactive questions.

Players can create accounts, log in, select difficulty levels, answer programming questions and track their scores.

## Features

- User registration and login
- Unique usernames
- Secure password hashing using PBKDF2
- Easy, Medium and Hard difficulty levels
- 150 programming questions
- Automatic score calculation
- Individual user score tracking
- MySQL database integration
- Persistent score storage

## Technologies Used

- Java
- MySQL
- JDBC
- MySQL Connector/J
- Git and GitHub

## Project Structure

```text
CODEXA/
├── database/
│   └── codexa.sql
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── src/
│   ├── App.java
│   ├── AuthManager.java
│   ├── DatabaseManager.java
│   ├── DBTest.java
│   ├── Game.java
│   ├── Player.java
│   ├── Question.java
│   └── QuestionBank.java
├── .gitignore
└── README.md
```

## Requirements

- JDK 17 or later
- MySQL Server
- MySQL Workbench (recommended)
- Git

## Installation and Setup

### 1. Clone the repository

```bash
git clone https://github.com/g5-0172/CODEXA.git
cd CODEXA
```

### 2. Set up the database

1. Open MySQL Workbench.
2. Open `database/codexa.sql`.
3. Execute the SQL script.
4. Confirm that the `codexa` database and its tables have been created.

### 3. Configure database
