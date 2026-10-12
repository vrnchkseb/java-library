package library.jdbc;

import library.models.Author;
import library.models.Book;
import library.models.Genre;
import library.repositories.BookRepositoryInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcBookRepository implements BookRepositoryInterface {

    @Override
    public Book create(String title, Author author, int year, Genre genre, int pages) {
        String sql = "INSERT INTO books (title, author_id, genre_id, year, pages) VALUES (?, ?, ?, ?, ?) RETURNING id";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, title);
            statement.setInt(2, author.getId());
            statement.setInt(3, genre.getId());
            statement.setInt(4, year);
            statement.setInt(5, pages);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    int id = resultSet.getInt("id");
                    return new Book(id, title, author, year, genre, pages);
                }
                throw new IllegalStateException("Не удалось получить ID созданной книги");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при создании книги", e);
        }
    }

    @Override
    public Book findById(int id) {
        String sql = "SELECT b.id, b.title, b.year, b.pages, " +
                "a.id AS author_id, a.first_name, a.last_name, a.country, " +
                "g.id AS genre_id, g.name AS genre_name, g.description " +
                "FROM books b " +
                "JOIN authors a ON b.author_id = a.id " +
                "JOIN genres g ON b.genre_id = g.id " +
                "WHERE b.id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return mapBook(resultSet);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске книги", e);
        }
    }

    @Override
    public List<Book> findAll() {
        String sql = "SELECT b.id, b.title, b.year, b.pages, " +
                "a.id AS author_id, a.first_name, a.last_name, a.country, " +
                "g.id AS genre_id, g.name AS genre_name, g.description " +
                "FROM books b " +
                "JOIN authors a ON b.author_id = a.id " +
                "JOIN genres g ON b.genre_id = g.id " +
                "ORDER BY b.id";
        List<Book> books = new ArrayList<>();
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                books.add(mapBook(resultSet));
            }
            return books;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении списка книг", e);
        }
    }

    @Override
    public boolean update(Book updatedBook) {
        String sql = "UPDATE books SET title = ?, author_id = ?, genre_id = ?, year = ?, pages = ? WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, updatedBook.getTitle());
            statement.setInt(2, updatedBook.getAuthor().getId());
            statement.setInt(3, updatedBook.getGenre().getId());
            statement.setInt(4, updatedBook.getYear());
            statement.setInt(5, updatedBook.getPages());
            statement.setInt(6, updatedBook.getId());
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении книги", e);
        }
    }

    @Override
    public boolean deleteById(int id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении книги", e);
        }
    }

    private Book mapBook(ResultSet resultSet) throws SQLException {
        int authorId = resultSet.getInt("author_id");
        String firstName = resultSet.getString("first_name");
        String lastName = resultSet.getString("last_name");
        String country = resultSet.getString("country");
        Author author = new Author(authorId, firstName, lastName, country);

        int genreId = resultSet.getInt("genre_id");
        String genreName = resultSet.getString("genre_name");
        String description = resultSet.getString("description");
        Genre genre = new Genre(genreId, genreName, description);

        int id = resultSet.getInt("id");
        String title = resultSet.getString("title");
        int year = resultSet.getInt("year");
        int pages = resultSet.getInt("pages");
        return new Book(id, title, author, year, genre, pages);
    }
}