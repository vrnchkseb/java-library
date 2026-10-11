package library.services;

import library.models.Author;
import library.models.Book;
import library.repositories.AuthorRepositoryInterface;
import library.repositories.BookRepositoryInterface ;

import java.util.List;

public class AuthorService implements ServiceInterface<Author> {

    private final AuthorRepositoryInterface authorRepository;
    private final BookRepositoryInterface bookRepository;

    public AuthorService(AuthorRepositoryInterface authorRepository, BookRepositoryInterface bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public Author create(String firstName, String lastName, String country) {
        validateAuthorData(firstName, lastName, country);
        return authorRepository.create(firstName.trim(), lastName.trim(), country.trim());
    }

    @Override
    public Author getById(int id) {
        return authorRepository.findById(id);
    }

    @Override
    public List<Author> getAll() {
        return authorRepository.findAll();
    }

    public boolean update(int id, String firstName, String lastName, String country) {
        validateAuthorData(firstName, lastName, country);
        Author updatedAuthor = new Author(
                id,
                firstName.trim(),
                lastName.trim(),
                country.trim()
        );
        return authorRepository.update(updatedAuthor);
    }

    @Override
    public boolean delete(int id) {
        if (authorRepository.findById(id) == null) {
            return false;
        }
        for (Book book : bookRepository.findAll()) {
            if (book.getAuthor().getId() == id) {
                throw new IllegalStateException(
                        "Нельзя удалить автора, у которого есть книги"
                );
            }
        }
        return authorRepository.deleteById(id);
    }

    private void validateAuthorData(String firstName, String lastName, String country) {

        ValidationUtils.requireNotBlank(firstName, "Имя автора");
        ValidationUtils.requireNotBlank(lastName, "Фамилия автора");
        ValidationUtils.requireNotBlank(country, "Страна автора");
    }
}