import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseManager {

    private static final String URL =
            "jdbc:mysql://localhost:3306/codexa";

    private static final String USER =
            System.getenv("CODEXA_DB_USER");

    private static final String PASSWORD =
            System.getenv("CODEXA_DB_PASSWORD");

    // Establish database connection
    public static Connection getConnection() throws SQLException {

        if (USER == null || USER.isBlank()
                || PASSWORD == null || PASSWORD.isEmpty()) {

            throw new SQLException(
                    "Database credentials are missing. "
                    + "Please configure CODEXA_DB_USER and CODEXA_DB_PASSWORD."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Retrieve player's name
    public static String getUserName(int userId) {

        if (userId <= 0) {
            System.out.println("Invalid user ID.");
            return "Player";
        }

        String sql = "SELECT name FROM users WHERE user_id = ?";

        try (Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getString("name");
                }
            }

            System.out.println("Player not found.");

        } catch (SQLException e) {
            handleDatabaseError(e, "retrieve player name");
        }

        return "Player";
    }

    // Retrieve username
    public static String getUsername(int userId) {

        if (userId <= 0) {
            System.out.println("Invalid user ID.");
            return "Unknown";
        }

        String sql = "SELECT username FROM users WHERE user_id = ?";

        try (Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getString("username");
                }
            }

            System.out.println("Username not found.");

        } catch (SQLException e) {
            handleDatabaseError(e, "retrieve username");
        }

        return "Unknown";
    }

    // Retrieve cumulative score
    public static int getTotalScore(int userId) {

        if (userId <= 0) {
            System.out.println("Invalid user ID.");
            return 0;
        }

        String sql =
                "SELECT COALESCE(SUM(score), 0) AS total " +
                "FROM scores WHERE user_id = ?";

        try (Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt("total");
                }
            }

        } catch (SQLException e) {
            handleDatabaseError(e, "retrieve total score");
        }

        return 0;
    }

    // Validate score and difficulty
    private static boolean isValidScore(int score, String difficulty) {

        if (score < 0) {
            System.out.println("Score cannot be negative.");
            return false;
        }

        if (difficulty == null || difficulty.isBlank()) {
            System.out.println("Difficulty level is required.");
            return false;
        }

        difficulty = difficulty.trim();

        if (!difficulty.equalsIgnoreCase("Easy")
                && !difficulty.equalsIgnoreCase("Medium")
                && !difficulty.equalsIgnoreCase("Hard")) {

            System.out.println("Invalid difficulty level.");
            return false;
        }

        return true;
    }

    // Save score using user ID
    public static boolean saveScore(
            int userId,
            int score,
            String difficulty) {

        if (userId <= 0) {
            System.out.println("Invalid user ID.");
            return false;
        }

        if (!isValidScore(score, difficulty)) {
            return false;
        }

        String sql =
                "INSERT INTO scores (user_id, score, difficulty) " +
                "VALUES (?, ?, ?)";

        try (Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            statement.setInt(2, score);
            statement.setString(3, difficulty.trim());

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected == 1) {
                return true;
            }

            System.out.println("Score insertion failed.");
            return false;

        } catch (SQLException e) {
            handleDatabaseError(e, "save score");
            return false;
        }
    }

    // Save score using username (method overloading)
    public static boolean saveScore(
            String username,
            String playerName,
            int score,
            String difficulty) {

        if (username == null || username.isBlank()) {
            System.out.println("Username is required.");
            return false;
        }

        username = username.trim();

        if (username.length() > 30) {
            System.out.println("Invalid username.");
            return false;
        }

        if (!isValidScore(score, difficulty)) {
            return false;
        }

        String sql =
                "INSERT INTO scores (user_id, score, difficulty) " +
                "SELECT user_id, ?, ? FROM users WHERE username = ?";

        try (Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setInt(1, score);
            statement.setString(2, difficulty.trim());
            statement.setString(3, username);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected == 1) {
                return true;
            }

            System.out.println("User not found.");
            return false;

        } catch (SQLException e) {
            handleDatabaseError(e, "save score using username");
            return false;
        }
    }

    // Centralized database exception handling
    private static void handleDatabaseError(
            SQLException e, String operation) {

        System.out.println("Unable to " + operation + ".");

        String sqlState = e.getSQLState();
        int errorCode = e.getErrorCode();

        if (errorCode == 1045) {

            System.out.println(
                    "Database authentication failed. "
                    + "Check your database credentials."
            );

        } else if (errorCode == 1049) {

            System.out.println(
                    "Database does not exist. "
                    + "Please execute the codexa.sql script."
            );

        } else if (errorCode == 1146) {

            System.out.println(
                    "Required database table does not exist."
            );

        } else if (errorCode == 1452) {

            System.out.println(
                    "Cannot save score because the user does not exist."
            );

        } else if (sqlState != null && sqlState.startsWith("08")) {

            System.out.println(
                    "Database connection failed. "
                    + "Please check whether MySQL is running."
            );

        } else if (USER == null || USER.isBlank()
                || PASSWORD == null || PASSWORD.isEmpty()) {

            System.out.println(
                    "Please configure the database environment variables."
            );

        } else {

            System.out.println(
                    "A database error occurred. Error code: " + errorCode
            );
        }
    }
}