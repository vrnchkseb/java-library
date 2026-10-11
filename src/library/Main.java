package library;

import library.console.ConsoleMain;
import library.controllers.AuthorController;
import library.controllers.BookController;
import library.controllers.GenreController;
import library.database.DataGenerator;
import library.database.InMemoryDatabase;
import library.repositories.AuthorRepository;
import library.repositories.BookRepository;
import library.repositories.GenreRepository;
import library.services.AuthorService;
import library.services.BookService;
import library.services.GenreService;

public class Main {

    public static void main(String[] args) {
        InMemoryDatabase database = new InMemoryDatabase();
        DataGenerator dataGenerator = new DataGenerator(database);
        dataGenerator.generateDatabase();
        BookRepository bookRepository = new BookRepository(database);
        AuthorRepository authorRepository = new AuthorRepository(database);
        GenreRepository genreRepository = new GenreRepository(database);
        BookService bookService = new BookService(bookRepository, authorRepository, genreRepository);
        AuthorService authorService = new AuthorService(authorRepository, bookRepository);
        GenreService genreService = new GenreService(genreRepository, bookRepository);
        BookController bookController = new BookController(bookService);
        AuthorController authorController = new AuthorController(authorService);
        GenreController genreController = new GenreController(genreService);
        ConsoleMain console = new ConsoleMain(bookController, authorController, genreController);
        console.start();
    }
}