package library.controllers;

import library.models.Author;
import library.models.Book;
import library.models.Genre;
import library.services.BookService;

import java.util.List;

public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    public Book create(String title, Author author, Genre genre, int year, int pages) {
        return bookService.create(title, author, genre, year, pages);
    }

    public Book getById(int id) {
        return bookService.getById(id);
    }

    public List<Book> getAll() {
        return bookService.getAll();
    }

    public boolean update(int id, String title, Author author, Genre genre, int year, int pages) {
        return bookService.update(id, title, author, genre, year, pages);
    }

    public void validateYear(int year) {
        bookService.validateYear(year);
    }

    public void validatePages(int pages) {
        bookService.validatePages(pages);
    }

    public boolean delete(int id) {
        return bookService.delete(id);
    }
}