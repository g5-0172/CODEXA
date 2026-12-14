import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;

import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AuthManager {

    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private static final String PREFIX = "PBKDF2";

    public static boolean register(String name, String username, String password) {

        if (name == null || username == null || password == null
                || name.isBlank()
                || username.isBlank()
                || password.isBlank()) {

            System.out.println("All fields are required.");
            return false;
        }

        name = name.trim();
        username = username.trim();

        if (name.length() > 100) {
            System.out.println("Name cannot exceed 100 characters.");
            return false;
        }

        if (username.length() > 30) {
            System.out.println("Username cannot exceed 30 characters.");
            return false;
        }

        String checkSql = "SELECT user_id FROM users WHERE username = ?";

        String insertSql = "INSERT INTO users (name, username, password_hash) VALUES (?, ?, ?)";

        try (Connection connection = DatabaseManager.getConnection()) {

            try (PreparedStatement checkStatement =
                    connection.prepareStatement(checkSql)) {

                checkStatement.setString(1, username);

                try (ResultSet result = checkStatement.executeQuery()) {

                    if (result.next()) {
                        System.out.println("Username already exists. Try another username.");
                        return false;
                    }
                }
            }

            String hashedPassword = hashPassword(password);

            try (PreparedStatement insertStatement =
                    connection.prepareStatement(insertSql)) {

                insertStatement.setString(1, name);
                insertStatement.setString(2, username);
                insertStatement.setString(3, hashedPassword);

                insertStatement.executeUpdate();

                System.out.println("Registration successful!");
                return true;
            }

        } catch (SQLException | GeneralSecurityException e) {

            System.out.println("Registration failed!");
            e.printStackTrace();
            return false;
        }
    }

    public static int login(String username, String password) {

        if (username == null || password == null
                || username.isBlank()
                || password.isEmpty()) {

            System.out.println("Username and password are required.");
            return -1;
        }

        username = username.trim();

        if (username.length() > 30) {
            System.out.println("Invalid username or password.");
            return -1;
        }

        String sql = "SELECT user_id, password_hash FROM users WHERE username = ?";

        try (Connection connection = DatabaseManager.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    int userId = result.getInt("user_id");
                    String storedPassword = result.getString("password_hash");

                    boolean validPassword;

                    if (storedPassword != null
                            && storedPassword.startsWith(PREFIX + "$")) {

                        validPassword = verifyPassword(password, storedPassword);

                    } else {

                        validPassword = password.equals(storedPassword);

                        if (validPassword) {

                            String newHash = hashPassword(password);

                            updatePasswordHash(connection, userId, newHash);
                        }
                    }

                    if (validPassword) {
                        System.out.println("Login successful!");
                        return userId;
                    }
                }
            }

            System.out.println("Invalid username or password.");
            return -1;

        } catch (SQLException | GeneralSecurityException e) {

            System.out.println("Login failed!");
            e.printStackTrace();
            return -1;
        }
    }

    private static String hashPassword(String password)
            throws GeneralSecurityException {

        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
        );

        try {

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            return PREFIX + "$" + ITERATIONS + "$"
                    + Base64.getEncoder().encodeToString(salt) + "$"
                    + Base64.getEncoder().encodeToString(hash);

        } finally {
            spec.clearPassword();
        }
    }

    private static boolean verifyPassword(String password, String storedHash)
            throws GeneralSecurityException {

        String[] parts = storedHash.split("\\$");

        if (parts.length != 4 || !PREFIX.equals(parts[0])) {
            return false;
        }

        int iterations;

        try {
            iterations = Integer.parseInt(parts[1]);

            if (iterations < 1 || iterations > 1000000) {
                return false;
            }

            byte[] salt = Base64.getDecoder().decode(parts[2]);
            byte[] originalHash = Base64.getDecoder().decode(parts[3]);

            if (salt.length != SALT_LENGTH || originalHash.length == 0) {
                return false;
            }

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    iterations,
                    originalHash.length * 8
            );

            try {

                SecretKeyFactory factory =
                        SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

                byte[] newHash = factory.generateSecret(spec).getEncoded();

                return MessageDigest.isEqual(originalHash, newHash);

            } finally {
                spec.clearPassword();
            }

        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    private static void updatePasswordHash(
            Connection connection,
            int userId,
            String newHash) throws SQLException {

        String sql = "UPDATE users SET password_hash = ? WHERE user_id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, newHash);
            statement.setInt(2, userId);

            statement.executeUpdate();
        }
    }
}