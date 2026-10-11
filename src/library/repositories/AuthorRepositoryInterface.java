package library.repositories;

import library.models.Author;

import java.util.List;

public interface AuthorRepositoryInterface {
    Author create(String firstName, String lastName, String country);
    Author findById(int id);
    List<Author> findAll();
    boolean update(Author updatedAuthor);
    boolean deleteById(int id);
}