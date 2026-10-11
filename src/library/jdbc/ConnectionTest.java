package library.jdbc;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionTest {
    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {
            System.out.println("Подключение к PostgreSQL успешно!");
        } catch (SQLException | IllegalStateException e) {
            System.out.println("Ошибка подключения: " + e.getMessage());
        }
    }
}