package library.repositories;

import library.database.InMemoryDatabase;
import library.models.Author;

import java.util.List;

public class InMemoryAuthorRepository implements AuthorRepositoryInterface {

    private final InMemoryDatabase database;

    public InMemoryAuthorRepository(InMemoryDatabase database) {
        this.database = database;
    }

    @Override
    public Author findById(int id) {
        for (Author author : database.getAuthors()) {
            if (author.getId() == id) {
                return author;
            }
        }

        return null;
    }

    @Override
    public List<Author> findAll() {
        return database.getAuthors();
    }

    @Override
    public boolean update(Author updatedAuthor) {
        Author author = findById(updatedAuthor.getId());
        if (author == null) {
            return false;
        }
        author.setFirstName(updatedAuthor.getFirstName());
        author.setLastName(updatedAuthor.getLastName());
        author.setCountry(updatedAuthor.getCountry());
        return true;
    }

    @Override
    public boolean deleteById(int id) {
        Author author = findById(id);
        if (author == null) {
            return false;
        }
        database.getAuthors().remove(author);
        return true;
    }

    @Override
    public Author create(String firstName, String lastName, String country) {
        Author author = new Author(database.generateAuthorId(), firstName, lastName, country);
        database.getAuthors().add(author);
        return author;
    }
}
