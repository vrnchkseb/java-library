package library.jdbc;

import library.models.Author;
import library.repositories.AuthorRepositoryInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcAuthorRepository implements AuthorRepositoryInterface {

    @Override
    public Author create(String firstName, String lastName, String country) {
        String sql = "INSERT INTO authors (first_name, last_name, country) VALUES (?, ?, ?) RETURNING id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setString(3, country);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    return new Author(id, firstName, lastName, country);
                }
                throw new IllegalStateException("Не удалось получить ID созданного автора");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при создании автора", e);
        }
    }

    @Override
    public Author findById(int id) {
        String sql = "SELECT id, first_name, last_name, country FROM authors WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapAuthor(resultSet);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске автора", e);
        }
    }

    @Override
    public List<Author> findAll() {
        String sql = "SELECT id, first_name, last_name, country FROM authors ORDER BY id";
        List<Author> authors = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                authors.add(mapAuthor(resultSet));
            }
            return authors;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении списка авторов", e);
        }
    }

    @Override
    public boolean update(Author updatedAuthor) {
        String sql = "UPDATE authors SET first_name = ?, last_name = ?, country = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, updatedAuthor.getFirstName());
            statement.setString(2, updatedAuthor.getLastName());
            statement.setString(3, updatedAuthor.getCountry());
            statement.setInt(4, updatedAuthor.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении автора", e);
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM authors WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении автора", e);
        }
    }

    private Author mapAuthor(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String firstName = resultSet.getString("first_name");
        String lastName = resultSet.getString("last_name");
        String country = resultSet.getString("country");
        return new Author(id, firstName, lastName, country);
    }
}