import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBTest {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println("      CODEXA DATABASE TEST");
        System.out.println("==================================");

        try (Connection connection = DatabaseManager.getConnection()) {

            // Test database connectivity
            if (!connection.isValid(5)) {
                System.out.println("Database connection is invalid.");
                return;
            }

            System.out.println("Database connection successful!");
            System.out.println("Database: " + connection.getCatalog());

            // Check required tables and columns
            boolean usersValid = checkTable(
                    connection,
                    "users",
                    new String[]{
                        "user_id",
                        "name",
                        "username",
                        "password_hash",
                        "created_at"
                    }
            );

            boolean scoresValid = checkTable(
                    connection,
                    "scores",
                    new String[]{
                        "score_id",
                        "user_id",
                        "score",
                        "difficulty",
                        "played_at"
                    }
            );

            // Display database statistics
            if (usersValid && scoresValid) {

                System.out.println("\nDatabase structure verified!");

                displayStatistics(connection);

                System.out.println("\nCODEXA database is ready!");

            } else {

                System.out.println("\nDatabase structure is incomplete.");
                System.out.println(
                        "Please verify the codexa.sql script."
                );
            }

        } catch (SQLException e) {

            System.out.println("\nDatabase test failed!");

            if (e.getErrorCode() == 1045) {
                System.out.println("Invalid database credentials.");

            } else if (e.getErrorCode() == 1049) {
                System.out.println("CODEXA database does not exist.");

            } else if (e.getSQLState() != null
                    && e.getSQLState().startsWith("08")) {

                System.out.println(
                        "Unable to connect. Check whether MySQL is running."
                );

            } else {
                System.out.println("Error: " + e.getMessage());
            }

        } finally {

            System.out.println("\nDatabase test completed.");
            System.out.println("==================================");
        }
    }

    // Verify table existence and required columns
    private static boolean checkTable(
            Connection connection,
            String tableName,
            String[] requiredColumns) throws SQLException {

        String sql =
                "SELECT COLUMN_NAME " +
                "FROM INFORMATION_SCHEMA.COLUMNS " +
                "WHERE TABLE_SCHEMA = DATABASE() " +
                "AND TABLE_NAME = ?";

        boolean[] found = new boolean[requiredColumns.length];
        boolean tableExists = false;

        try (PreparedStatement statement =
                connection.prepareStatement(sql)) {

            statement.setString(1, tableName);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    tableExists = true;

                    String columnName =
                            result.getString("COLUMN_NAME");

                    for (int i = 0; i < requiredColumns.length; i++) {

                        if (requiredColumns[i].equalsIgnoreCase(columnName)) {
                            found[i] = true;
                        }
                    }
                }
            }
        }

        if (!tableExists) {
            System.out.println("\nMissing table: " + tableName);
            return false;
        }

        System.out.println("\nTable found: " + tableName);

        boolean allColumnsPresent = true;

        for (int i = 0; i < requiredColumns.length; i++) {

            if (found[i]) {
                System.out.println(
                        "[PASS] Column found: " + requiredColumns[i]
                );
            } else {
                System.out.println(
                        "[FAIL] Missing column: " + requiredColumns[i]
                );

                allColumnsPresent = false;
            }
        }

        return allColumnsPresent;
    }

    // Display total registered users and score records
    private static void displayStatistics(
            Connection connection) throws SQLException {

        String sql =
                "SELECT " +
                "(SELECT COUNT(*) FROM users) AS total_users, " +
                "(SELECT COUNT(*) FROM scores) AS total_scores";

        try (PreparedStatement statement =
                connection.prepareStatement(sql);
                ResultSet result = statement.executeQuery()) {

            if (result.next()) {

                System.out.println("\n========== DATABASE STATISTICS ==========");

                System.out.println(
                        "Total registered users: "
                        + result.getInt("total_users")
                );

                System.out.println(
                        "Total score records: "
                        + result.getInt("total_scores")
                );
            }
        }
    }
}