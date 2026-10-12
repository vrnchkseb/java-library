package library.repositories;

import library.database.InMemoryDatabase;
import library.models.Author;
import library.models.Book;
import library.models.Genre;

import java.util.List;

public class InMemoryBookRepository implements BookRepositoryInterface{

    private final InMemoryDatabase database;

    public InMemoryBookRepository(InMemoryDatabase database) {
        this.database = database;
    }

    @Override
    public Book findById(int id) {
        for (Book book : database.getBooks()) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    @Override
    public List<Book> findAll() {
        return database.getBooks();
    }

    @Override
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

    @Override
    public boolean deleteById(int id) {
        Book book = findById(id);
        if (book == null) {
            return false;
        }
        database.getBooks().remove(book);
        return true;
    }

    @Override
    public Book create(String title, Author author, int year, Genre genre, int pages) {
        Book book = new Book(database.generateBookId(), title, author, year, genre, pages);
        database.getBooks().add(book);
        return book;
    }
}