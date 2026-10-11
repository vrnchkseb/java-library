package library.repositories;

import library.models.Book;

import java.util.List;

public interface BookRepositoryInterface {
    int getNextId();
    void save(Book book);
    Book findById(int id);
    List<Book> findAll();
    boolean update(Book updatedBook);
    boolean deleteById(int id);
}