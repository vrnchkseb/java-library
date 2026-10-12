package library.repositories;

import library.models.Author;
import library.models.Book;
import library.models.Genre;

import java.util.List;

public interface BookRepositoryInterface {
    Book create(String title, Author author, int year, Genre genre, int pages);
    Book findById(int id);
    List<Book> findAll();
    boolean update(Book updatedBook);
    boolean deleteById(int id);
}