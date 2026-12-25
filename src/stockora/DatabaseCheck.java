package stockora;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseCheck {

    public static void main(String[] args) {

        try (Connection connection = DatabaseConnection.getConnection()) {
            System.out.println("PostgreSQL connection successful!");
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
}
 
