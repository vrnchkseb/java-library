package library.services;

import library.models.Book;
import library.models.Genre;
import library.repositories.BookRepository;
import library.repositories.GenreRepository;

import java.util.List;

public class GenreService implements ServiceInterface<Genre> {

    private final GenreRepository genreRepository;
    private final BookRepository bookRepository;

    public GenreService(GenreRepository genreRepository, BookRepository bookRepository) {
        this.genreRepository = genreRepository;
        this.bookRepository = bookRepository;
    }

    public Genre create(String name, String description) {
        validateGenreData(name, description);
        Genre genre = new Genre(
                genreRepository.getNextId(),
                name.trim(),
                description.trim()
        );
        genreRepository.save(genre);
        return genre;
    }

    @Override
    public Genre getById(int id) {
        return genreRepository.findById(id);
    }

    @Override
    public List<Genre> getAll() {
        return genreRepository.findAll();
    }

    public boolean update(int id, String name, String description) {
        validateGenreData(name, description);
        Genre updatedGenre = new Genre(
                id,
                name.trim(),
                description.trim()
        );
        return genreRepository.update(updatedGenre);
    }

    @Override
    public boolean delete(int id) {
        if (genreRepository.findById(id) == null) {
            return false;
        }
//        for (Book book : bookRepository.findAll()) {
//            if (book.getGenre().getId() == id) {
//                throw new IllegalStateException(
//                        "Нельзя удалить жанр, который используется книгами"
//                );
//            }
//        }
        return genreRepository.deleteById(id);
    }

    private void validateGenreData(String name, String description) {
        ValidationUtils.requireNotBlank(name, "Название жанра");
        ValidationUtils.requireNotBlank(description, "Описание жанра");
    }
}