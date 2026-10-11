package library.services;

import library.models.Author;
import library.models.Book;
import library.models.Genre;
import library.repositories.AuthorRepositoryInterface;
import library.repositories.BookRepositoryInterface;
import library.repositories.GenreRepositoryInterface;

import java.time.Year;
import java.util.List;

public class BookService implements ServiceInterface<Book> {

    private final BookRepositoryInterface bookRepository;
    private final AuthorRepositoryInterface authorRepository;
    private final GenreRepositoryInterface genreRepository;

    public BookService(BookRepositoryInterface bookRepository, AuthorRepositoryInterface authorRepository, GenreRepositoryInterface genreRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
    }

    public Book create(String title, Author author, Genre genre, int year, int pages) {
        validateBookData(title, author, genre, year, pages);
        Book book = new Book(
                bookRepository.getNextId(),
                title.trim(),
                author,
                year,
                genre,
                pages
        );
        bookRepository.save(book);
        return book;
    }

    @Override
    public Book getById(int id) {
        return bookRepository.findById(id);
    }

    @Override
    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public boolean update(int id, String title, Author author, Genre genre, int year, int pages) {
        validateBookData(title, author, genre, year, pages);
        Book updatedBook = new Book(
                id,
                title.trim(),
                author,
                year,
                genre,
                pages
        );
        return bookRepository.update(updatedBook);
    }

    @Override
    public boolean delete(int id) {
        return bookRepository.deleteById(id);
    }

    private void validateBookData(String title, Author author, Genre genre, int year, int pages) {
        ValidationUtils.requireNotBlank(title, "Название книги");
        ValidationUtils.requirePositive(year, "Год издания");
        ValidationUtils.requirePositive(pages, "Количество страниц");
        if (year > Year.now().getValue()) {
            throw new IllegalArgumentException(
                    "Год издания не может быть больше текущего"
            );
        }
        if (author == null) {
            throw new IllegalArgumentException(
                    "Автор не может быть пустым"
            );
        }
        if (authorRepository.findById(author.getId()) == null) {
            throw new IllegalArgumentException(
                    "Автор должен быть добавлен в базу перед созданием книги"
            );
        }
        if (genre == null) {
            throw new IllegalArgumentException(
                    "Жанр не может быть пустым"
            );
        }
        if (genreRepository.findById(genre.getId()) == null) {
            throw new IllegalArgumentException(
                    "Жанр должен быть добавлен в базу перед созданием книги"
            );
        }
    }
}