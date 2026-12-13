import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthManager {

    // Register a new user
    public static boolean register(
            String name,
            String username,
            String password) {

        String sql =
                "INSERT INTO users (name, username, password_hash) "
                + "VALUES (?, ?, ?)";

        try (
            Connection connection = DatabaseManager.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setString(1, name);
            statement.setString(2, username);
            statement.setString(3, password);

            statement.executeUpdate();

            System.out.println("Registration successful!");
            System.out.println("You can now log in to CODEXA.");

            return true;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                System.out.println("Username already exists!");
            } else {
                System.out.println("Registration failed.");
                e.printStackTrace();
            }

            return false;
        }
    }


    // Login an existing user
    public static int login(
            String username,
            String password) {

        String sql =
                "SELECT user_id FROM users "
                + "WHERE username = ? AND password_hash = ?";

        try (
            Connection connection = DatabaseManager.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setString(1, username);
            statement.setString(2, password);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    System.out.println("Login successful!");
                    return result.getInt("user_id");
                }
            }

            System.out.println("Invalid username or password.");

        } catch (SQLException e) {

            System.out.println("Login failed.");
            e.printStackTrace();
        }

        return -1;
    }
}

