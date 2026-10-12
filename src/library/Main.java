package library;

import library.console.ConsoleMain;
import library.controllers.AuthorController;
import library.controllers.BookController;
import library.controllers.GenreController;
import library.jdbc.JdbcAuthorRepository;
import library.jdbc.JdbcBookRepository;
import library.jdbc.JdbcGenreRepository;
import library.repositories.AuthorRepositoryInterface;
import library.repositories.BookRepositoryInterface;
import library.repositories.GenreRepositoryInterface;
import library.services.AuthorService;
import library.services.BookService;
import library.services.GenreService;

public class Main {

    public static void main(String[] args) {
        AuthorRepositoryInterface authorRepository = new JdbcAuthorRepository();
        GenreRepositoryInterface genreRepository = new JdbcGenreRepository();
        BookRepositoryInterface bookRepository = new JdbcBookRepository();

        AuthorService authorService = new AuthorService(authorRepository, bookRepository);
        GenreService genreService = new GenreService(genreRepository, bookRepository);
        BookService bookService = new BookService(bookRepository, authorRepository, genreRepository);

        AuthorController authorController = new AuthorController(authorService);
        GenreController genreController = new GenreController(genreService);
        BookController bookController = new BookController(bookService);

        ConsoleMain consoleMain = new ConsoleMain(bookController, authorController, genreController);
        consoleMain.start();
    }
}