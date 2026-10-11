package library.controllers;

import library.models.Author;
import library.services.AuthorService;

import java.util.List;

public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    public Author create(String firstName, String lastName, String country) {
        return authorService.create(firstName, lastName, country);
    }

    public Author getById(int id) {
        return authorService.getById(id);
    }

    public List<Author> getAll() {
        return authorService.getAll();
    }

    public boolean update(int id, String firstName, String lastName, String country) {
        return authorService.update(id, firstName, lastName, country);
    }

    public boolean delete(int id) {
        return authorService.delete(id);
    }
}