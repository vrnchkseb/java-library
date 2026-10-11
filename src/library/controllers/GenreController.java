package library.controllers;

import library.models.Genre;
import library.services.GenreService;

import java.util.List;

public class GenreController {

    private final GenreService genreService;

    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    public Genre create(String name, String description) {
        return genreService.create(name, description);
    }

    public Genre getById(int id) {
        return genreService.getById(id);
    }

    public List<Genre> getAll() {
        return genreService.getAll();
    }

    public boolean update(int id, String name, String description) {
        return genreService.update(id, name, description);
    }

    public boolean delete(int id) {
        return genreService.delete(id);
    }
}