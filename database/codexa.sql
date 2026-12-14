CREATE DATABASE IF NOT EXISTS codexa;

USE codexa;

CREATE TABLE IF NOT EXISTS scores_legacy (
    id INT AUTO_INCREMENT PRIMARY KEY,
    player_name VARCHAR(100) NOT NULL,
    score INT NOT NULL,
    difficulty VARCHAR(20),
    played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    username VARCHAR(30) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS scores (
    score_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    score INT NOT NULL,
    difficulty VARCHAR(20),
    played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_scores_users
        FOREIGN KEY (user_id)
        REFERENCES users(user_id)
);

SHOW TABLES;

DESCRIBE users;

DESCRIBE scores;

DESCRIBE scores_legacy;

SELECT user_id, name, username, created_at
FROM users;

SELECT *
FROM scores;

SELECT user_id, name, username
FROM users
WHERE username = 'siyagaba';

SELECT *
FROM scores
WHERE user_id = (
    SELECT user_id
    FROM users
    WHERE username = 'siyagaba'
);

SELECT COALESCE(SUM(score), 0) AS total_score
FROM scores
WHERE user_id = 1;

SELECT
    users.user_id,
    users.name,
    users.username,
    scores.score,
    scores.difficulty,
    scores.played_at
FROM users
LEFT JOIN scores
    ON users.user_id = scores.user_id;

SELECT *
FROM scores_legacy;

SELECT COUNT(*) AS total_users
FROM users;

SELECT COUNT(*) AS total_score_records
FROM scores;
