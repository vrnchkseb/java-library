package library;

import library.console.ConsoleMain;
import library.controllers.AuthorController;
import library.controllers.BookController;
import library.controllers.GenreController;
import library.database.DataGenerator;
import library.database.InMemoryDatabase;
import library.repositories.InMemoryAuthorRepository;
import library.repositories.InMemoryBookRepository;
import library.repositories.InMemoryGenreRepository;
import library.services.AuthorService;
import library.services.BookService;
import library.services.GenreService;

public class Main {

    public static void main(String[] args) {
        InMemoryDatabase database = new InMemoryDatabase();
        DataGenerator dataGenerator = new DataGenerator(database);
        dataGenerator.generateDatabase();
        InMemoryBookRepository inMemoryBookRepository = new InMemoryBookRepository(database);
        InMemoryAuthorRepository inMemoryAuthorRepository = new InMemoryAuthorRepository(database);
        InMemoryGenreRepository inMemoryGenreRepository = new InMemoryGenreRepository(database);
        BookService bookService = new BookService(inMemoryBookRepository, inMemoryAuthorRepository, inMemoryGenreRepository);
        AuthorService authorService = new AuthorService(inMemoryAuthorRepository, inMemoryBookRepository);
        GenreService genreService = new GenreService(inMemoryGenreRepository, inMemoryBookRepository);
        BookController bookController = new BookController(bookService);
        AuthorController authorController = new AuthorController(authorService);
        GenreController genreController = new GenreController(genreService);
        ConsoleMain console = new ConsoleMain(bookController, authorController, genreController);
        console.start();
    }
}