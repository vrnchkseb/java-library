package library.repositories;

import library.database.InMemoryDatabase;
import library.models.Book;

import java.util.List;

public class BookRepository {

    private final InMemoryDatabase database;

    public BookRepository(InMemoryDatabase database) {
        this.database = database;
    }

    public void save(Book book) {
        database.getBooks().add(book);
    }

    public Book findById(int id) {
        for (Book book : database.getBooks()) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<Book> findAll() {
        return database.getBooks();
    }

    public boolean update(Book updatedBook) {
        Book book = findById(updatedBook.getId());
        if (book == null) {
            return false;
        }
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setGenre(updatedBook.getGenre());
        book.setYear(updatedBook.getYear());
        book.setPages(updatedBook.getPages());
        return true;
    }

    public boolean deleteById(int id) {
        Book book = findById(id);
        if (book == null) {
            return false;
        }
        database.getBooks().remove(book);
        return true;
    }

    public int getNextId() {
        return database.generateBookId();
    }
}