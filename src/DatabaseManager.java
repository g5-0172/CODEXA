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

    public static Connection getConnection() throws SQLException {

        if (USER == null || PASSWORD == null) {
            throw new SQLException(
                    "Database credentials are not configured."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static String getUserName(int userId) {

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

        } catch (SQLException e) {
            System.out.println("Unable to get player name.");
            e.printStackTrace();
        }

        return "Player";
    }

    public static String getUsername(int userId) {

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

        } catch (SQLException e) {
            System.out.println("Unable to get username.");
            e.printStackTrace();
        }

        return "Unknown";
    }

    public static int getTotalScore(int userId) {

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
            System.out.println("Unable to get total score.");
            e.printStackTrace();
        }

        return 0;
    }

    public static boolean saveScore(
            int userId,
            int score,
            String difficulty) {

        String sql =
                "INSERT INTO scores (user_id, score, difficulty) " +
                "VALUES (?, ?, ?)";

        try (Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setInt(1, userId);
            statement.setInt(2, score);
            statement.setString(3, difficulty);

            statement.executeUpdate();

            return true;

        } catch (SQLException e) {
            System.out.println("Unable to save score.");
            e.printStackTrace();
            return false;
        }
    }
    public static boolean saveScore(
            String username,
            String playerName,
            int score,
            String difficulty) {

        String sql = "SELECT user_id FROM users WHERE username = ?";

        try (Connection connection = getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    int userId = result.getInt("user_id");

                    return saveScore(userId, score, difficulty);
                }
            }

            System.out.println("User not found.");
            return false;

        } catch (SQLException e) {
            System.out.println("Unable to save score.");
            e.printStackTrace();
            return false;
        }
    }
}
