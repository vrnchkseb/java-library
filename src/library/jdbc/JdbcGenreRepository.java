package library.jdbc;

import library.models.Genre;
import library.repositories.GenreRepositoryInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcGenreRepository implements GenreRepositoryInterface {

    @Override
    public Genre create(String name, String description) {
        String sql = "INSERT INTO genres (name, description) VALUES (?, ?) RETURNING id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, description);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    return new Genre(id, name, description);
                }
                throw new IllegalStateException("Не удалось получить ID созданного жанра");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при создании жанра", e);
        }
    }

    @Override
    public Genre findById(int id) {
        String sql = "SELECT id, name, description FROM genres WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapGenre(resultSet);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске жанра", e);
        }
    }

    @Override
    public List<Genre> findAll() {
        String sql = "SELECT id, name, description FROM genres ORDER BY id";
        List<Genre> genres = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                genres.add(mapGenre(resultSet));
            }
            return genres;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении списка жанров", e);
        }
    }

    @Override
    public boolean update(Genre updatedGenre) {
        String sql = "UPDATE genres SET name = ?, description = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, updatedGenre.getName());
            statement.setString(2, updatedGenre.getDescription());
            statement.setInt(3, updatedGenre.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении жанра", e);
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM genres WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении жанра", e);
        }
    }

    private Genre mapGenre(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String name = resultSet.getString("name");
        String description = resultSet.getString("description");
        return new Genre(id, name, description);
    }
}