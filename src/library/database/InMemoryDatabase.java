package library.database;

import library.models.Author;
import library.models.Book;
import library.models.Genre;

import java.util.ArrayList;
import java.util.List;

public class InMemoryDatabase {

    private final List<Book> books = new ArrayList<>();
    private final List<Author> authors = new ArrayList<>();
    private final List<Genre> genres = new ArrayList<>();

    private int bookIdCounter = 1;
    private int authorIdCounter = 1;
    private int genreIdCounter = 1;

    public int generateBookId() {
        return bookIdCounter++;
    }

    public int generateAuthorId() {
        return authorIdCounter++;
    }

    public int generateGenreId() {
        return genreIdCounter++;
    }

    public List<Book> getBooks() {
        return books;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public List<Genre> getGenres() {
        return genres;
    }
}