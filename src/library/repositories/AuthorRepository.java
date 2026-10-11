package library.repositories;

import library.database.InMemoryDatabase;
import library.models.Author;

import java.util.List;

public class AuthorRepository {

    private final InMemoryDatabase database;

    public AuthorRepository(InMemoryDatabase database) {
        this.database = database;
    }

    public void save(Author author) {
        database.getAuthors().add(author);
    }

    public Author findById(int id) {
        for (Author author : database.getAuthors()) {
            if (author.getId() == id) {
                return author;
            }
        }

        return null;
    }

    public List<Author> findAll() {
        return database.getAuthors();
    }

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

    public boolean deleteById(int id) {
        Author author = findById(id);
        if (author == null) {
            return false;
        }
        database.getAuthors().remove(author);
        return true;
    }

    public int getNextId() {
        return database.generateAuthorId();
    }
}