import java.sql.Connection;
import java.sql.SQLException;

public class DBTest {

    public static void main(String[] args) {

        System.out.println("Testing CODEXA database...");

        try (Connection connection = DatabaseManager.getConnection()) {

            if (connection != null) {
                System.out.println("Database connection successful!");
                System.out.println("CODEXA database is ready!");
            }

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }

        System.out.println("Database test completed.");
    }
}
