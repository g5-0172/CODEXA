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

    // Connect to MySQL
   public static Connection getConnection() throws SQLException {

    return DriverManager.getConnection(URL, USER, PASSWORD);

}


    // Get user's name
    public static String getUserName(int userId) {

        String sql =
                "SELECT name FROM users WHERE user_id = ?";

        try (
            Connection connection = getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getString("name");
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve user name.");
            e.printStackTrace();
        }

        return null;
    }


    // Get user's username
    public static String getUsername(int userId) {

        String sql =
                "SELECT username FROM users WHERE user_id = ?";

        try (
            Connection connection = getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getString("username");
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve username.");
            e.printStackTrace();
        }

        return null;
    }


    // Get user's total score
    public static int getTotalScore(int userId) {

        String sql =
                "SELECT COALESCE(SUM(score), 0) AS total_score "
                + "FROM scores WHERE user_id = ?";

        try (
            Connection connection = getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt("total_score");
                }
            }

        } catch (SQLException e) {
            System.out.println("Could not retrieve total score.");
            e.printStackTrace();
        }

        return 0;
    }


    // Save completed round score
    public static void saveScore(
            int userId,
            int score,
            String difficulty) {

        String sql =
                "INSERT INTO scores (user_id, score, difficulty) "
                + "VALUES (?, ?, ?)";

        try (
            Connection connection = getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setInt(1, userId);
            statement.setInt(2, score);
            statement.setString(3, difficulty);

            statement.executeUpdate();

            System.out.println("Score saved successfully!");

        } catch (SQLException e) {
            System.out.println("Could not save score.");
            e.printStackTrace();
        }
    }
}
