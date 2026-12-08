package library.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/library_db";
    private static final String USER = "postgres";

    public static Connection getConnection() throws SQLException {
        String password = System.getenv("LIBRARY_DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new IllegalStateException("Не задана переменная окружения LIBRARY_DB_PASSWORD");
        }
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Драйвер PostgreSQL не найден", e);
        }
        return DriverManager.getConnection(URL, USER, password);
    }
}